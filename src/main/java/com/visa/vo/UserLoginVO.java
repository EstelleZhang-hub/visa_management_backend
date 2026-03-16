package com.visa.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 用户登录响应VO
 * 
 * @author System
 * @since 2026-03-16
 */
@Data
public class UserLoginVO implements Serializable {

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
     * JWT Token
     */
    private String token;
}
