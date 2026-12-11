package com.example.finaljavaapi.mapper;

import com.example.finaljavaapi.dto.Question;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface QuestionMapper {

  @Select("""
    select id, question_text, choice_1, choice_2, choice_3, choice_4
    from travel_quiz
    where genre = ${genre}
    order by id
  """)
  List<Question> selectQuestionByGenre(String genre);
}
