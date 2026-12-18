package com.example.finaljavaapi.service;

import com.example.finaljavaapi.dto.Question;
import com.example.finaljavaapi.dto.QuestionAnswer;
import com.example.finaljavaapi.dto.QuestionResponse;
import com.example.finaljavaapi.mapper.QuestionMapper;
import com.example.finaljavaapi.repository.QuestionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class QuestionService {
  private final QuestionRepository questionRepository;
  private final QuestionMapper questionMapper;

  public QuestionService(QuestionRepository questionRepository, QuestionMapper questionMapper) {
    this.questionRepository = questionRepository;
    this.questionMapper = questionMapper;
  }

  //ジャンル分け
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

  //回答
  public QuestionAnswer checkAnswer(int questionId, int selectedChoice) {
    if (selectedChoice < 1 || selectedChoice > 4) {
      throw new ResponseStatusException(
              HttpStatus.NOT_FOUND, "問題が見つかりません");
    }

    //問題を取得
    Question question = questionMapper.selectQuestionById(questionId);

    if (question == null) {
      throw new ResponseStatusException(
              HttpStatus.NOT_FOUND, "問題が見つかりません");
    }

    //問題から正答番号を取得
    int correctChoice = question.getCorrectChoice();

    boolean correct = correctChoice == selectedChoice;

    return  new QuestionAnswer(correct, correctChoice, question.getExplanation());
  }
}
