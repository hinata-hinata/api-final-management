package com.example.finaljavaapi.dto;

import lombok.Data;

public record QuestionAnswer(
        boolean correct,
        int correctChoice,
        String explanation
) {}

//回答に使用する