package com.visa.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 申请查询DTO
 * 
 * @author System
 * @since 2026-03-16
 */
@Data
public class ApplicationQueryDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 申请编号
     */
    private String applicationNo;

    /**
     * 申请人姓名
     */
    private String name;

    /**
     * 状态
     */
    private String status;

    /**
     * 当前页码
     */
    private Integer current = 1;

    /**
     * 每页大小
     */
    private Integer size = 10;
}
