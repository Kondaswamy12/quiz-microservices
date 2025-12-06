package com.gks.quiz_service.service;


import com.gks.quiz_service.interservice.QuizInterface;
import com.gks.quiz_service.model.QuestionWrapper;
import com.gks.quiz_service.model.Quiz;
import com.gks.quiz_service.model.Response;
import com.gks.quiz_service.repo.Quizrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {
    @Autowired
    QuizInterface quizInterface;
    @Autowired
    Quizrepo quizrepo;
    public Integer createQuiz(String categoryName, Integer numQuestions, String title) {
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(quizInterface.getQuestionsForQuiz(categoryName, numQuestions));
        quizrepo.save(quiz);
        return quiz.getId();
    }

    public List<QuestionWrapper> getQuestions(Integer quizId) {
        return quizInterface.getQuestionsFromId(quizrepo.findById(quizId).get().getQuestionIds());
    }

    public Integer getScore(Integer quizId, List<Response> responses) {

        return quizInterface.getScore(responses);
    }
}
