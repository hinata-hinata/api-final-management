package com.example.finaljavaapi.dto;

import java.util.List;

public record QuestionResponse (
  int id,
  String questionText,
  List<String> choices
) {}

//出題用