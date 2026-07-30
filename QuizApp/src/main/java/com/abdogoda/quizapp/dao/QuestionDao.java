package com.abdogoda.quizapp.dao;

import com.abdogoda.quizapp.models.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {

    List<Question> findByCategory(String category);
    List<Question> findByDifficultyLevel(String difficultyLevel);
    List<Question> findByCategoryAndDifficultyLevel(String category, String difficultyLevel);

    @Query(value = """
        SELECT *
        FROM questions
        WHERE category = :category
        ORDER BY RANDOM()
        LIMIT :limit
        """, nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(
        @Param("category") String category,
        @Param("limit") Integer limit
    );
}
