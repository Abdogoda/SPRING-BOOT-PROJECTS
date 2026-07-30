package com.abdogoda.quizapp.resource;

import lombok.Data;

@Data
public class QuestionResponse {

    private Integer id;
    private String questionTitle;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
}
