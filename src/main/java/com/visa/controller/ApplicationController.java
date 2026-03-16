package com.visa.controller;

import com.visa.common.BusinessException;
import com.visa.common.Result;
import com.visa.dto.ApplicationUpdateDTO;
import com.visa.service.VisaApplicationService;
import com.visa.vo.ApplicationVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 申请控制器（申请人）
 * 
 * @author System
 * @since 2026-03-16
 */
@Slf4j
@RestController
@RequestMapping("/application")
@Api(tags = "申请管理（申请人）")
public class ApplicationController {

    @Autowired
    private VisaApplicationService applicationService;

    /**
     * 创建申请
     */
    @PostMapping("/create")
    @ApiOperation("创建申请")
    public Result<String> createApplication(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String role = (String) request.getAttribute("role");
        
        if (!"APPLICANT".equals(role)) {
            throw new BusinessException("只有申请人可以创建申请");
        }
        
        String applicationNo = applicationService.createApplication(userId);
        return Result.success("创建成功", applicationNo);
    }

    /**
     * 更新申请（保存草稿）
     */
    @PostMapping("/update")
    @ApiOperation("更新申请（保存草稿）")
    public Result<String> updateApplication(@Validated @RequestBody ApplicationUpdateDTO updateDTO,
                                            HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String role = (String) request.getAttribute("role");
        
        if (!"APPLICANT".equals(role)) {
            throw new BusinessException("只有申请人可以更新申请");
        }
        
        applicationService.updateApplication(updateDTO, userId);
        return Result.success("保存成功");
    }

    /**
     * 提交申请
     */
    @PostMapping("/submit/{applicationId}")
    @ApiOperation("提交申请")
    public Result<String> submitApplication(@PathVariable Long applicationId,
                                            HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String role = (String) request.getAttribute("role");
        
        if (!"APPLICANT".equals(role)) {
            throw new BusinessException("只有申请人可以提交申请");
        }
        
        applicationService.submitApplication(applicationId, userId);
        return Result.success("提交成功");
    }

    /**
     * 查询我的申请列表
     */
    @GetMapping("/my-list")
    @ApiOperation("查询我的申请列表")
    public Result<List<ApplicationVO>> getMyApplications(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String role = (String) request.getAttribute("role");
        
        if (!"APPLICANT".equals(role)) {
            throw new BusinessException("只有申请人可以查看自己的申请");
        }
        
        List<ApplicationVO> applications = applicationService.getMyApplications(userId);
        return Result.success(applications);
    }

    /**
     * 根据申请编号查询申请
     */
    @GetMapping("/by-no/{applicationNo}")
    @ApiOperation("根据申请编号查询申请")
    public Result<ApplicationVO> getApplicationByNo(@PathVariable String applicationNo, 
                                                     HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String role = (String) request.getAttribute("role");
        
        if (!"APPLICANT".equals(role)) {
            throw new BusinessException("只有申请人可以查看自己的申请");
        }
        
        ApplicationVO application = applicationService.getApplicationByNo(applicationNo, userId);
        return Result.success(application);
    }

    /**
     * 查询申请详情
     */
    @GetMapping("/detail/{applicationId}")
    @ApiOperation("查询申请详情")
    public Result<ApplicationVO> getApplicationDetail(@PathVariable Long applicationId, 
                                                      HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String role = (String) request.getAttribute("role");
        
        if (!"APPLICANT".equals(role)) {
            throw new BusinessException("只有申请人可以查看自己的申请");
        }
        
        ApplicationVO application = applicationService.getApplicationDetail(applicationId, userId);
        return Result.success(application);
    }
}
