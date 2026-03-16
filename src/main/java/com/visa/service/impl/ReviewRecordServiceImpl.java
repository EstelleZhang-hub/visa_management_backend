package com.visa.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.visa.common.BusinessException;
import com.visa.dto.ReviewDTO;
import com.visa.entity.ReviewRecord;
import com.visa.entity.VisaApplication;
import com.visa.mapper.ReviewRecordMapper;
import com.visa.mapper.VisaApplicationMapper;
import com.visa.service.ReviewRecordService;
import com.visa.vo.ReviewRecordVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 审核记录服务实现类
 * 
 * @author System
 * @since 2026-03-16
 */
@Slf4j
@Service
public class ReviewRecordServiceImpl implements ReviewRecordService {

    @Autowired
    private ReviewRecordMapper reviewRecordMapper;

    @Autowired
    private VisaApplicationMapper applicationMapper;

    /**
     * 审核申请
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void reviewApplication(ReviewDTO reviewDTO, Long reviewerId, String reviewerName) {
        // 查询申请
        VisaApplication application = applicationMapper.selectById(reviewDTO.getApplicationId());
        if (application == null) {
            throw new BusinessException("申请不存在");
        }

        // 验证状态
        if ("DRAFT".equals(application.getStatus())) {
            throw new BusinessException("草稿状态的申请不能审核");
        }

        // 验证审核结果
        String reviewResult = reviewDTO.getReviewResult();
        if (!"APPROVED".equals(reviewResult) && !"REJECTED".equals(reviewResult) && !"NEED_SUPPLEMENT".equals(reviewResult)) {
            throw new BusinessException("审核结果不合法");
        }

        // 创建审核记录
        ReviewRecord record = new ReviewRecord();
        record.setApplicationId(reviewDTO.getApplicationId());
        record.setReviewerId(reviewerId);
        record.setReviewerName(reviewerName);
        record.setReviewResult(reviewResult);
        record.setReviewComment(reviewDTO.getReviewComment());
        record.setReviewTime(LocalDateTime.now());

        int result = reviewRecordMapper.insert(record);
        if (result <= 0) {
            throw new BusinessException("保存审核记录失败");
        }

        // 更新申请状态
        application.setStatus(reviewResult);
        int updateResult = applicationMapper.updateById(application);
        if (updateResult <= 0) {
            throw new BusinessException("更新申请状态失败");
        }

        log.info("审核申请成功，申请ID：{}，审核结果：{}，审核员：{}", reviewDTO.getApplicationId(), reviewResult, reviewerName);
    }

    /**
     * 查询申请的审核记录
     */
    @Override
    public List<ReviewRecordVO> getReviewRecords(Long applicationId) {
        LambdaQueryWrapper<ReviewRecord> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ReviewRecord::getApplicationId, applicationId)
                .orderByDesc(ReviewRecord::getReviewTime);

        List<ReviewRecord> records = reviewRecordMapper.selectList(queryWrapper);

        return records.stream().map(record -> {
            ReviewRecordVO vo = new ReviewRecordVO();
            BeanUtils.copyProperties(record, vo);
            return vo;
        }).collect(Collectors.toList());
    }
}
