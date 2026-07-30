package com.abdogoda.quizapp.controllers;

import com.abdogoda.quizapp.dto.QuizRequest;
import com.abdogoda.quizapp.models.Quiz;
import com.abdogoda.quizapp.dto.SubmitQuizRequest;
import com.abdogoda.quizapp.resource.QuizAnswerResponse;
import com.abdogoda.quizapp.resource.QuizResponse;
import com.abdogoda.quizapp.services.QuizService;
import com.abdogoda.quizapp.traits.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("quizzes")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<QuizResponse>> show(@PathVariable Integer id) {
        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Quiz retrieved successfully",
                        quizService.getById(id)
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Quiz>> store(
            @RequestBody QuizRequest quizRequest){
        Quiz quiz = quizService.createQuiz(quizRequest);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                true,
                                "Quiz created successfully",
                                quiz
                        )
                );
    }

    @PostMapping("/{id}/submit")
    public ResponseEntity<ApiResponse<QuizAnswerResponse>> submit(
            @PathVariable Integer id,
            @RequestBody SubmitQuizRequest quizRequest){
        QuizAnswerResponse result = quizService.submitQuiz(id, quizRequest);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Quiz submitted successfully",
                        result
                )
        );
    }
}
