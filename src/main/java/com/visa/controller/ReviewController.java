package com.visa.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.visa.common.BusinessException;
import com.visa.common.Result;
import com.visa.dto.ApplicationQueryDTO;
import com.visa.dto.ReviewDTO;
import com.visa.service.ReviewRecordService;
import com.visa.service.VisaApplicationService;
import com.visa.vo.ApplicationVO;
import com.visa.vo.ReviewRecordVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 审核控制器（审核员）
 * 
 * @author System
 * @since 2026-03-16
 */
@Slf4j
@RestController
@RequestMapping("/review")
@Api(tags = "审核管理（审核员）")
public class ReviewController {

    @Autowired
    private VisaApplicationService applicationService;

    @Autowired
    private ReviewRecordService reviewRecordService;

    /**
     * 分页查询申请列表
     */
    @PostMapping("/application-page")
    @ApiOperation("分页查询申请列表")
    public Result<Page<ApplicationVO>> getApplicationPage(@RequestBody ApplicationQueryDTO queryDTO,
                                                           HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        
        if (!"REVIEWER".equals(role)) {
            throw new BusinessException("只有审核员可以查看申请列表");
        }
        
        Page<ApplicationVO> page = applicationService.getApplicationPage(queryDTO);
        return Result.success(page);
    }

    /**
     * 查询申请详情
     */
    @GetMapping("/application-detail/{applicationId}")
    @ApiOperation("查询申请详情")
    public Result<ApplicationVO> getApplicationDetail(@PathVariable Long applicationId,
                                                      HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        
        if (!"REVIEWER".equals(role)) {
            throw new BusinessException("只有审核员可以查看申请详情");
        }
        
        ApplicationVO application = applicationService.getApplicationDetailForReviewer(applicationId);
        return Result.success(application);
    }

    /**
     * 审核申请
     */
    @PostMapping("/submit")
    @ApiOperation("审核申请")
    public Result<String> reviewApplication(@Validated @RequestBody ReviewDTO reviewDTO,
                                            HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        
        if (!"REVIEWER".equals(role)) {
            throw new BusinessException("只有审核员可以审核申请");
        }
        
        Long reviewerId = (Long) request.getAttribute("userId");
        String reviewerName = (String) request.getAttribute("username");
        
        reviewRecordService.reviewApplication(reviewDTO, reviewerId, reviewerName);
        return Result.success("审核成功");
    }

    /**
     * 查询审核记录
     */
    @GetMapping("/records/{applicationId}")
    @ApiOperation("查询审核记录")
    public Result<List<ReviewRecordVO>> getReviewRecords(@PathVariable Long applicationId,
                                                          HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        
        if (!"REVIEWER".equals(role)) {
            throw new BusinessException("只有审核员可以查看审核记录");
        }
        
        List<ReviewRecordVO> records = reviewRecordService.getReviewRecords(applicationId);
        return Result.success(records);
    }
}
