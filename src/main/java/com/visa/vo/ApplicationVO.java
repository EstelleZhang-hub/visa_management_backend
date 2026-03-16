package com.visa.vo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 申请信息响应VO
 * 
 * @author System
 * @since 2026-03-16
 */
@Data
public class ApplicationVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 申请ID
     */
    private Long id;

    /**
     * 申请编号
     */
    private String applicationNo;

    /**
     * 申请人ID
     */
    private Long userId;

    /**
     * 申请人姓名
     */
    private String userName;

    /**
     * 签证类型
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

    /**
     * 状态
     */
    private String status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 提交时间
     */
    private LocalDateTime submitTime;
}
