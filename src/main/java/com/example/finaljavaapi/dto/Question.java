package com.example.finaljavaapi.dto;

import lombok.Data;

@Data
public class Question {
  private int id;
  private String questionText;
  private String choice1;
  private String choice2;
  private String choice3;
  private String choice4;
  private String correctChoice;
  private String explanation;
  private String genre;
}
