package com.visa.service;

import com.visa.dto.ReviewDTO;
import com.visa.vo.ReviewRecordVO;

import java.util.List;

/**
 * 审核记录服务接口
 * 
 * @author System
 * @since 2026-03-16
 */
public interface ReviewRecordService {

    /**
     * 审核申请
     * 
     * @param reviewDTO 审核信息
     * @param reviewerId 审核员ID
     * @param reviewerName 审核员姓名
     */
    void reviewApplication(ReviewDTO reviewDTO, Long reviewerId, String reviewerName);

    /**
     * 查询申请的审核记录
     * 
     * @param applicationId 申请ID
     * @return 审核记录列表
     */
    List<ReviewRecordVO> getReviewRecords(Long applicationId);
}
