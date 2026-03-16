package com.visa.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 签证申请实体类
 * 
 * @author System
 * @since 2026-03-16
 */
@Data
@TableName("visa_application")
public class VisaApplication implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 申请编号（唯一）
     */
    private String applicationNo;

    /**
     * 申请人ID
     */
    private Long userId;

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

    /**
     * 状态：DRAFT-草稿，SUBMITTED-已提交，APPROVED-审核通过，REJECTED-审核拒绝，NEED_SUPPLEMENT-需补充资料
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
