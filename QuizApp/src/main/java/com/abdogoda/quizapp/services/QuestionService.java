package com.abdogoda.quizapp.services;

import com.abdogoda.quizapp.dao.QuestionDao;
import com.abdogoda.quizapp.exceptions.ApiException;
import com.abdogoda.quizapp.models.Question;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    private final QuestionDao questionDao;

    public QuestionService(QuestionDao questionDao) {
        this.questionDao = questionDao;
    }

    public List<Question> getAll(String category, String difficultyLevel) {
        if (category != null && difficultyLevel != null) {
            return questionDao.findByCategoryAndDifficultyLevel(category, difficultyLevel);
        }

        if (category != null) {
            return questionDao.findByCategory(category);
        }

        if (difficultyLevel != null) {
            return questionDao.findByDifficultyLevel(difficultyLevel);
        }

        return questionDao.findAll();
    }

    public Question getQuestionById(Integer id) {
        return questionDao.findById(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        "Question with id " + id + " not found"
                ));
    }

    public Long count() {
        return questionDao.count();
    }

    public Question createQuestion(Question question) {
        return questionDao.save(question);
    }

    public Question updateQuestion(Integer id, Question updatedQuestion) {

        Question question = getQuestionById(id);

        question.setQuestionTitle(updatedQuestion.getQuestionTitle());
        question.setCategory(updatedQuestion.getCategory());
        question.setOption1(updatedQuestion.getOption1());
        question.setOption2(updatedQuestion.getOption2());
        question.setOption3(updatedQuestion.getOption3());
        question.setOption4(updatedQuestion.getOption4());
        question.setRightAnswer(updatedQuestion.getRightAnswer());
        question.setDifficultyLevel(updatedQuestion.getDifficultyLevel());

        return questionDao.save(question);
    }

    public void deleteQuestion(Integer id) {

        Question question = getQuestionById(id);

        questionDao.delete(question);
    }
}