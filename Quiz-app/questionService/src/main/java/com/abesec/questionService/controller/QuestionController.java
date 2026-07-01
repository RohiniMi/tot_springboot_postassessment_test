package com.abesec.questionService.controller;

import com.abesec.questionService.model.QuestionModel;
import com.abesec.questionService.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/question")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    @GetMapping
    public List<QuestionModel> getAllQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping("/{id}")
    public QuestionModel getQuestionById(@PathVariable Long id){
        return questionService.getQuestionById(id);
    }

    @PostMapping
    public String createQuestion(@RequestBody QuestionModel ques) {
        return questionService.createQuestion(ques);
    }
    @PutMapping("/{id}")
            public String updateQuestion(@PathVariable Long id, @RequestBody QuestionModel ques){
        return questionService.updateQuestion(id,ques);
        }

        @DeleteMapping("/{id}")
        public String deleteQuestionById(@PathVariable Long id){
            return questionService.deleteQuestionById(id);
        }


}
