package com.gks.quiz_service.interservice;


import com.gks.quiz_service.model.QuestionWrapper;
import com.gks.quiz_service.model.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QUESTION-SERVICE")
public  interface QuizInterface {
    @GetMapping("question/generate")
    public  List<Integer> getQuestionsForQuiz
            (@RequestParam String categoryName, @RequestParam Integer numQuestions);
    @PostMapping("question/getQuestionsForQuiz")
    public  List<QuestionWrapper> getQuestionsFromId(@RequestBody List<Integer> questionIds);

    @PostMapping("question/getScore")
    public  Integer getScore(@RequestBody List<Response> responses);

}
