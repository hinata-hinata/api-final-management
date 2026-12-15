package com.example.finaljavaapi.service;

import com.example.finaljavaapi.dto.Question;
import com.example.finaljavaapi.dto.QuestionResponse;
import com.example.finaljavaapi.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
  private final QuestionRepository questionRepository;

  public QuestionService(QuestionRepository questionRepository) {
    this.questionRepository = questionRepository;
  }

  public List<QuestionResponse> findByGenre(String genre) {
    return questionRepository.findByGenre(genre).stream()
            .map(question -> new QuestionResponse(
                    question.getId(),
                    question.getQuestionText(),
                    List.of(
                            question.getChoice1(),
                            question.getChoice2(),
                            question.getChoice3(),
                            question.getChoice4()
                    )
            ))
            .toList();
  }
}
