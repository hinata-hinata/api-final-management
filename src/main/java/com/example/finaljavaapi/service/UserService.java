package com.example.finaljavaapi.service;

import com.example.finaljavaapi.dto.User;
import com.example.finaljavaapi.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService{
  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public User selectUserByUsername(String username){
    return userRepository.selectUserByUsername(username);
  }
}
