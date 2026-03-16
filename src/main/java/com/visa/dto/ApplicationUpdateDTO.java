package com.visa.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 更新申请DTO
 * 
 * @author System
 * @since 2026-03-16
 */
@Data
public class ApplicationUpdateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 申请ID
     */
    @NotNull(message = "申请ID不能为空")
    private Long id;

    /**
     * 签证类型：旅游/商务/探亲/留学
     */
    private String visaType;

    /**
     * 预计出发时间
     */
    private LocalDate departureDate;

    /**
     * 停留时间
     */
    private String stayDuration;

    /**
     * 赴美目的
     */
    private String purpose;

    /**
     * 当前职业
     */
    private String occupation;

    /**
     * 工作单位/学校
     */
    private String companyOrSchool;

    /**
     * 学历
     */
    private String education;

    /**
     * 国际旅行经历
     */
    private String travelHistory;

    /**
     * 拒签历史
     */
    private String visaRejectHistory;

    /**
     * 其他补充说明
     */
    private String extraInfo;
}
