package com.gks.question_service.controller;

import com.gks.question_service.model.Question;

import com.gks.question_service.model.QuestionWrapper;
import com.gks.question_service.model.Response;
import com.gks.question_service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    @Autowired
    private QuestionService questionService;


    @GetMapping("allQuestions")
    public List<Question> getAllQuestions() {
        return questionService.getAllQuestions();

    }
    @PostMapping("addQuestion")
    public String addQuestion(@RequestBody Question question) {
        return questionService.addQuestion(question);
    }

    @GetMapping("getCategory/{category}")
    public List<Question> getCategory(@PathVariable String category ) {
        return questionService.getCategory(category);

    }
    @GetMapping("generate")
    public List<Integer> getQuestionsForQuiz
            (@RequestParam String categoryName, @RequestParam Integer numQuestions ){
        return questionService.getQuestionsForQuiz(categoryName, numQuestions);
    }
    @PostMapping("getQuestionsForQuiz")
    public List<QuestionWrapper> getQuestionsFromId(@RequestBody List<Integer> questionIds){
        return questionService.getQuestionsFromId(questionIds);
    }

    @PostMapping("getScore")
    public Integer getScore(@RequestBody List<Response> responses){

        return questionService.getScore(responses);
    }
}
