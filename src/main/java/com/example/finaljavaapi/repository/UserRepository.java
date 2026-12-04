package com.example.finaljavaapi.repository;

import com.example.finaljavaapi.dto.User;
import com.example.finaljavaapi.mapper.UserMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
  private final UserMapper userMapper;

  public UserRepository(UserMapper userMapper) {
    this.userMapper = userMapper;
  }

  public User selectUserByUsername(String username) {
    return userMapper.selectUserByUsername(username);
  }
}
