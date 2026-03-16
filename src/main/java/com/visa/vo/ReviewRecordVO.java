package com.visa.vo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 审核记录响应VO
 * 
 * @author System
 * @since 2026-03-16
 */
@Data
public class ReviewRecordVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 审核记录ID
     */
    private Long id;

    /**
     * 申请ID
     */
    private Long applicationId;

    /**
     * 审核员ID
     */
    private Long reviewerId;

    /**
     * 审核员姓名
     */
    private String reviewerName;

    /**
     * 审核结果
     */
    private String reviewResult;

    /**
     * 审核意见
     */
    private String reviewComment;

    /**
     * 审核时间
     */
    private LocalDateTime reviewTime;
}
