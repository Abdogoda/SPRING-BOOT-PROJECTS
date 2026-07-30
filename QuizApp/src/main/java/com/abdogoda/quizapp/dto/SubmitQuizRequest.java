package com.abdogoda.quizapp.dto;

import lombok.Data;

import java.util.List;

@Data
public class SubmitQuizRequest {
    private List<Integer> answers;
}
