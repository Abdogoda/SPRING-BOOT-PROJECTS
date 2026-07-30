package com.abdogoda.quizapp.resource;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class QuizAnswerResponse {

    private Integer quizId;
    private Integer score;
    private Integer totalQuestions;
    private Double percentage;
}
