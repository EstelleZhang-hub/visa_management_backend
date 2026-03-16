package com.visa.service;

import com.visa.dto.UserLoginDTO;
import com.visa.dto.UserRegisterDTO;
import com.visa.vo.UserInfoVO;
import com.visa.vo.UserLoginVO;

/**
 * 用户服务接口
 * 
 * @author System
 * @since 2026-03-16
 */
public interface UserService {

    /**
     * 用户注册
     * 
     * @param registerDTO 注册信息
     */
    void register(UserRegisterDTO registerDTO);

    /**
     * 用户登录
     * 
     * @param loginDTO 登录信息
     * @return 登录响应（包含Token）
     */
    UserLoginVO login(UserLoginDTO loginDTO);

    /**
     * 获取当前用户信息
     * 
     * @param userId 用户ID
     * @return 用户信息
     */
    UserInfoVO getCurrentUserInfo(Long userId);
}
