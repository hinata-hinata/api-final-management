package com.example.finaljavaapi.dto;


import lombok.Data;

@Data
public class User {
  private int id;
  private String username;
  private String passwordHash;
}
