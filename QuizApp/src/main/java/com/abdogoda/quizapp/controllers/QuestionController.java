package com.abdogoda.quizapp.controllers;

import com.abdogoda.quizapp.models.Question;
import com.abdogoda.quizapp.services.QuestionService;
import com.abdogoda.quizapp.traits.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Question>>> index(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String difficultyLevel
    ) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Questions retrieved successfully",
                        questionService.getAll(category, difficultyLevel)
                )
        );
    }

    @GetMapping("/count")
    public ResponseEntity<ApiResponse<Long>> count() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Questions count retrieved successfully",
                        questionService.count()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Question>> getQuestionById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Question retrieved successfully",
                        questionService.getQuestionById(id)
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Question>> store(
            @RequestBody Question question) {

        Question createdQuestion = questionService.createQuestion(question);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                true,
                                "Question created successfully",
                                createdQuestion
                        )
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Question>> update(
            @PathVariable Integer id,
            @RequestBody Question question) {

        Question updatedQuestion = questionService.updateQuestion(id, question);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Question updated successfully",
                        updatedQuestion
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable Integer id) {

        questionService.deleteQuestion(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Question deleted successfully",
                        null
                )
        );
    }
}