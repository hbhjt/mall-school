package com.mall.mall_demo.mapper;

import com.mall.mall_demo.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {

    int insertUser(User user);

    User selectByUsername(@Param("username") String username);

    User selectById(@Param("id") Long id);
}
