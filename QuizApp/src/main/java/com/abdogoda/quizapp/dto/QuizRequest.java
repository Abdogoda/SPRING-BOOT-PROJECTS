package com.abdogoda.quizapp.dto;

import lombok.Data;

@Data
public class QuizRequest {

    private String title;
    private String category;
    private Integer noOfQuestions;

}