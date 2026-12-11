package com.example.finaljavaapi.controller;

import com.example.finaljavaapi.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class mainController {
  private final UserService userService;

  public mainController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping("/sample")
   public String sample() {
    return "Hi there";
  }


}
