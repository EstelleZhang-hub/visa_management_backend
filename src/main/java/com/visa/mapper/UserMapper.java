package com.visa.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.visa.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户Mapper接口
 * 
 * @author System
 * @since 2026-03-16
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
