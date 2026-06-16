package com.example.pigfarm.mapper;

import com.example.pigfarm.domain.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper {
    User findByUsername(@Param("username") String username);
}
