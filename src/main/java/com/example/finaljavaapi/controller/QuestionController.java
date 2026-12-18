package com.example.finaljavaapi.controller;

import com.example.finaljavaapi.dto.QuestionAnswer;
import com.example.finaljavaapi.dto.QuestionResponse;
import com.example.finaljavaapi.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {
  private final QuestionService questionService;

  public QuestionController(QuestionService questionService) {
    this.questionService = questionService;
  }

  @GetMapping
  public List<QuestionResponse> findByGenre(@RequestParam("genre") String genre) {
    return questionService.findByGenre(genre);
  }

  @PostMapping("/{id}/answer")
  public QuestionAnswer answer(
          @PathVariable("id") int id,
          @RequestBody QuestionAnswer request) {
    return questionService.checkAnswer(id, request.selectedChoice());
  }
}
