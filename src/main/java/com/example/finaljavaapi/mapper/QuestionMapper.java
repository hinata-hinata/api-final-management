package com.example.finaljavaapi.mapper;

import com.example.finaljavaapi.dto.Question;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface QuestionMapper {

  //ジャンル分け
  @Select("""
    select id, question_text, choice_1, choice_2, choice_3, choice_4
    from questions
    where genre = #{genre}
    order by id
  """)
  List<Question> selectQuestionByGenre(String genre);

  //回答
  @Select("""
    select correct_choice, expranation
    from questions
    where id = #{id}
  """)
  Question selectQuestionById(int id);
}
