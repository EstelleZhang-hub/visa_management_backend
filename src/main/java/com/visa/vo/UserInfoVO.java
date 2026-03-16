package com.visa.vo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * 用户信息响应VO
 * 
 * @author System
 * @since 2026-03-16
 */
@Data
public class UserInfoVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private Long id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 角色
     */
    private String role;

    /**
     * 真实姓名
     */
    private String name;

    /**
     * 性别
     */
    private String gender;

    /**
     * 出生日期
     */
    private LocalDate birthDate;

    /**
     * 国籍
     */
    private String nationality;

    /**
     * 护照号码
     */
    private String passportNumber;

    /**
     * 当前住址
     */
    private String address;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;
}
