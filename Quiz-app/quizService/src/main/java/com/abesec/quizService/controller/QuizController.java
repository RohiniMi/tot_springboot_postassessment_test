package com.abesec.quizService.controller;

import com.abesec.quizService.dto.QuestionDTO;
import com.abesec.quizService.model.QuizModel;
import com.abesec.quizService.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {
    @Autowired
    private QuizService quizService;

    @PostMapping
    public ResponseEntity<QuizModel> createQuiz(@RequestBody QuizModel quiz) {
        QuizModel created = quizService.createQuiz(quiz);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<QuizModel>> getAllQuizzes() {
        return ResponseEntity.ok(quizService.getAllQuizzes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuizModel> getQuizById(@PathVariable Long id) {
        return ResponseEntity.ok(quizService.getQuizById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuizModel> updateQuiz(@PathVariable Long id, @RequestBody QuizModel quiz) {
        return ResponseEntity.ok(quizService.updateQuiz(id, quiz));
    }

    @DeleteMapping("/{id}")
    public String deleteQuiz(@PathVariable Long id) {
       return quizService.removeById(id);
    }
    @GetMapping("/question/{id}")
    public ResponseEntity<QuestionDTO> getQuestion(@PathVariable Long id) {
        return ResponseEntity.ok(quizService.getQuestionById(id));
    }
}