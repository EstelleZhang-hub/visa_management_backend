package com.visa.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.visa.common.BusinessException;
import com.visa.dto.ApplicationQueryDTO;
import com.visa.dto.ApplicationUpdateDTO;
import com.visa.entity.User;
import com.visa.entity.VisaApplication;
import com.visa.mapper.UserMapper;
import com.visa.mapper.VisaApplicationMapper;
import com.visa.service.VisaApplicationService;
import com.visa.vo.ApplicationVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 签证申请服务实现类
 * 
 * @author System
 * @since 2026-03-16
 */
@Slf4j
@Service
public class VisaApplicationServiceImpl implements VisaApplicationService {

    @Autowired
    private VisaApplicationMapper applicationMapper;

    @Autowired
    private UserMapper userMapper;

    /**
     * 创建申请
     */
    @Override
    public String createApplication(Long userId) {
        // 生成申请编号
        String applicationNo = generateApplicationNo();

        // 创建申请
        VisaApplication application = new VisaApplication();
        application.setApplicationNo(applicationNo);
        application.setUserId(userId);
        application.setStatus("DRAFT");

        int result = applicationMapper.insert(application);
        if (result <= 0) {
            throw new BusinessException("创建申请失败");
        }

        log.info("创建申请成功，申请编号：{}，用户ID：{}", applicationNo, userId);
        
        return applicationNo;
    }

    /**
     * 更新申请（保存草稿）
     */
    @Override
    public void updateApplication(ApplicationUpdateDTO updateDTO, Long userId) {
        // 查询申请
        VisaApplication application = applicationMapper.selectById(updateDTO.getId());
        if (application == null) {
            throw new BusinessException("申请不存在");
        }

        // 验证权限
        if (!application.getUserId().equals(userId)) {
            throw new BusinessException("无权操作此申请");
        }

        // 验证状态
        if (!"DRAFT".equals(application.getStatus())) {
            throw new BusinessException("只能修改草稿状态的申请");
        }

        // 更新申请信息
        BeanUtils.copyProperties(updateDTO, application);
        
        int result = applicationMapper.updateById(application);
        if (result <= 0) {
            throw new BusinessException("更新申请失败");
        }

        log.info("更新申请成功，申请ID：{}，用户ID：{}", updateDTO.getId(), userId);
    }

    /**
     * 提交申请
     */
    @Override
    public void submitApplication(Long applicationId, Long userId) {
        // 查询申请
        VisaApplication application = applicationMapper.selectById(applicationId);
        if (application == null) {
            throw new BusinessException("申请不存在");
        }

        // 验证权限
        if (!application.getUserId().equals(userId)) {
            throw new BusinessException("无权操作此申请");
        }

        // 验证状态
        if (!"DRAFT".equals(application.getStatus())) {
            throw new BusinessException("只能提交草稿状态的申请");
        }

        // 更新状态
        application.setStatus("SUBMITTED");
        application.setSubmitTime(LocalDateTime.now());

        int result = applicationMapper.updateById(application);
        if (result <= 0) {
            throw new BusinessException("提交申请失败");
        }

        log.info("提交申请成功，申请ID：{}，申请编号：{}", applicationId, application.getApplicationNo());
    }

    /**
     * 查询我的申请列表
     */
    @Override
    public List<ApplicationVO> getMyApplications(Long userId) {
        LambdaQueryWrapper<VisaApplication> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(VisaApplication::getUserId, userId)
                .orderByDesc(VisaApplication::getCreateTime);

        List<VisaApplication> applications = applicationMapper.selectList(queryWrapper);

        return applications.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    /**
     * 根据申请编号查询申请
     */
    @Override
    public ApplicationVO getApplicationByNo(String applicationNo, Long userId) {
        LambdaQueryWrapper<VisaApplication> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(VisaApplication::getApplicationNo, applicationNo)
                .eq(VisaApplication::getUserId, userId);

        VisaApplication application = applicationMapper.selectOne(queryWrapper);
        if (application == null) {
            throw new BusinessException("申请不存在");
        }

        return convertToVO(application);
    }

    /**
     * 查询申请详情
     */
    @Override
    public ApplicationVO getApplicationDetail(Long applicationId, Long userId) {
        VisaApplication application = applicationMapper.selectById(applicationId);
        if (application == null) {
            throw new BusinessException("申请不存在");
        }

        // 验证权限
        if (!application.getUserId().equals(userId)) {
            throw new BusinessException("无权查看此申请");
        }

        return convertToVO(application);
    }

    /**
     * 分页查询申请列表（审核员）
     */
    @Override
    public Page<ApplicationVO> getApplicationPage(ApplicationQueryDTO queryDTO) {
        Page<VisaApplication> page = new Page<>(queryDTO.getCurrent(), queryDTO.getSize());
        
        LambdaQueryWrapper<VisaApplication> queryWrapper = new LambdaQueryWrapper<>();
        
        // 按申请编号查询
        if (StringUtils.hasText(queryDTO.getApplicationNo())) {
            queryWrapper.eq(VisaApplication::getApplicationNo, queryDTO.getApplicationNo());
        }
        
        // 按状态筛选
        if (StringUtils.hasText(queryDTO.getStatus())) {
            queryWrapper.eq(VisaApplication::getStatus, queryDTO.getStatus());
        }
        
        // 按姓名查询（需要关联用户表）
        if (StringUtils.hasText(queryDTO.getName())) {
            LambdaQueryWrapper<User> userQueryWrapper = new LambdaQueryWrapper<>();
            userQueryWrapper.like(User::getName, queryDTO.getName());
            List<User> users = userMapper.selectList(userQueryWrapper);
            
            if (users.isEmpty()) {
                return new Page<>(queryDTO.getCurrent(), queryDTO.getSize());
            }
            
            List<Long> userIds = users.stream().map(User::getId).collect(Collectors.toList());
            queryWrapper.in(VisaApplication::getUserId, userIds);
        }
        
        queryWrapper.orderByDesc(VisaApplication::getCreateTime);
        
        Page<VisaApplication> applicationPage = applicationMapper.selectPage(page, queryWrapper);
        
        // 转换为VO
        Page<ApplicationVO> voPage = new Page<>(applicationPage.getCurrent(), applicationPage.getSize(), applicationPage.getTotal());
        List<ApplicationVO> voList = applicationPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        
        return voPage;
    }

    /**
     * 查询申请详情（审核员）
     */
    @Override
    public ApplicationVO getApplicationDetailForReviewer(Long applicationId) {
        VisaApplication application = applicationMapper.selectById(applicationId);
        if (application == null) {
            throw new BusinessException("申请不存在");
        }

        return convertToVO(application);
    }

    /**
     * 生成申请编号
     * 格式：VA + 年月日 + 4位流水号
     */
    private String generateApplicationNo() {
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        
        // 查询当天最大编号
        LambdaQueryWrapper<VisaApplication> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.likeRight(VisaApplication::getApplicationNo, "VA" + dateStr)
                .orderByDesc(VisaApplication::getApplicationNo)
                .last("LIMIT 1");
        
        VisaApplication lastApplication = applicationMapper.selectOne(queryWrapper);
        
        int sequence = 1;
        if (lastApplication != null) {
            String lastNo = lastApplication.getApplicationNo();
            String lastSeq = lastNo.substring(lastNo.length() - 4);
            sequence = Integer.parseInt(lastSeq) + 1;
        }
        
        return String.format("VA%s%04d", dateStr, sequence);
    }

    /**
     * 转换为VO
     */
    private ApplicationVO convertToVO(VisaApplication application) {
        ApplicationVO vo = new ApplicationVO();
        BeanUtils.copyProperties(application, vo);
        
        // 查询申请人姓名
        User user = userMapper.selectById(application.getUserId());
        if (user != null) {
            vo.setUserName(user.getName());
        }
        
        return vo;
    }
}
