package com.visa.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 审核记录实体类
 * 
 * @author System
 * @since 2026-03-16
 */
@Data
@TableName("review_record")
public class ReviewRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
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
     * 审核结果：APPROVED-通过，REJECTED-拒绝，NEED_SUPPLEMENT-需补充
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

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
