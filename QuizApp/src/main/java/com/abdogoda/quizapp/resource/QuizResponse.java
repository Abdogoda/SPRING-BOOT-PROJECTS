package com.abdogoda.quizapp.resource;

import lombok.Data;

import java.util.List;

@Data
public class QuizResponse {

    private Integer id;
    private String title;
    private List<QuestionResponse> questions;
}
