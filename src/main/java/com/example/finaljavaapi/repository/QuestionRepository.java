package com.example.finaljavaapi.repository;

import com.example.finaljavaapi.dto.Question;
import com.example.finaljavaapi.mapper.QuestionMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class QuestionRepository {
  private final QuestionMapper questionMapper;

  public QuestionRepository(QuestionMapper questionMapper) {
    this.questionMapper = questionMapper;
  }

  public List<Question> findByGenre(String genre){
    return questionMapper.selectQuestionByGenre(genre);
  }
}
