package com.example.finaljavaapi.mapper;

import com.example.finaljavaapi.dto.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

  @Select("select user_id, username, password_hash from users where username = #{username}")
  User selectUserByUsername(String username);
}
