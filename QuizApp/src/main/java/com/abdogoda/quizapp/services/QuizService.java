package com.abdogoda.quizapp.services;

import com.abdogoda.quizapp.dao.QuestionDao;
import com.abdogoda.quizapp.dao.QuizDao;
import com.abdogoda.quizapp.exceptions.ApiException;
import com.abdogoda.quizapp.models.Question;
import com.abdogoda.quizapp.models.Quiz;
import com.abdogoda.quizapp.dto.QuizRequest;
import com.abdogoda.quizapp.dto.SubmitQuizRequest;
import com.abdogoda.quizapp.resource.QuestionResponse;
import com.abdogoda.quizapp.resource.QuizAnswerResponse;
import com.abdogoda.quizapp.resource.QuizResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {

    private final QuizDao quizDao;
    private final QuestionDao questionDao;

    public QuizService(QuizDao quizDao, QuestionDao questionDao) {
        this.quizDao = quizDao;
        this.questionDao = questionDao;
    }

    public QuizResponse getById(Integer id) {
        Quiz quiz = getQuiz(id);

        QuizResponse quizResponse = new QuizResponse();

        quizResponse.setId(quiz.getId());
        quizResponse.setTitle(quiz.getTitle());
        List<QuestionResponse> questions = quiz.getQuestions()
                .stream()
                .map(this::mapQuestion)
                .toList();
        quizResponse.setQuestions(questions);

        return quizResponse;
    }

    public Quiz createQuiz(QuizRequest request) {

        List<Question> questions =
                questionDao.findRandomQuestionsByCategory(
                        request.getCategory(),
                        request.getNoOfQuestions()
                );

        Quiz quiz = new Quiz();

        quiz.setTitle(request.getTitle());
        quiz.setQuestions(questions);

        return quizDao.save(quiz);
    }

    public QuizAnswerResponse submitQuiz(Integer id, SubmitQuizRequest quizRequest) {
        Quiz quiz = getQuiz(id);

        List<Question> questions = quiz.getQuestions();
        List<Integer> answers = quizRequest.getAnswers();

        if (answers.size() != questions.size()) {
            throw new ApiException(
                    HttpStatus.BAD_REQUEST,
                    "Number of answers does not match number of questions " +  questions.size()
            );
        }

        int score = getScore(questions, answers);

        int total = questions.size() * 10;
        double percent = (double) (score * 100) / total;

        return new QuizAnswerResponse(
                quiz.getId(),
                score,
                questions.size(),
                percent
        );
    }

//    ====================================================
//    ================== HELPER METHODS ==================
//    ====================================================
    private Quiz getQuiz(Integer id) {
        return quizDao.findById(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        "No quiz found with id " + id
                ));
    }

    private QuestionResponse mapQuestion(Question question) {

        QuestionResponse dto = new QuestionResponse();

        dto.setId(question.getId());
        dto.setQuestionTitle(question.getQuestionTitle());
        dto.setOption1(question.getOption1());
        dto.setOption2(question.getOption2());
        dto.setOption3(question.getOption3());
        dto.setOption4(question.getOption4());

        return dto;
    }

    private static int getScore(List<Question> questions, List<Integer> answers) {
        int score = 0;
        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);

            if(question.getRightAnswer().equalsIgnoreCase(String.valueOf(answers.get(i)))){
                score++;
            }
        }
        return score * 10;
    }
}
