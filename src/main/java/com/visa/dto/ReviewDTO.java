package com.visa.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 审核DTO
 * 
 * @author System
 * @since 2026-03-16
 */
@Data
public class ReviewDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 申请ID
     */
    @NotNull(message = "申请ID不能为空")
    private Long applicationId;

    /**
     * 审核结果：APPROVED-通过，REJECTED-拒绝，NEED_SUPPLEMENT-需补充
     */
    @NotBlank(message = "审核结果不能为空")
    private String reviewResult;

    /**
     * 审核意见
     */
    private String reviewComment;
}
