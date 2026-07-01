package com.abesec.quizService.service;

import com.abesec.quizService.dto.QuestionDTO;
import com.abesec.quizService.model.QuizModel;
import com.abesec.quizService.repository.QuizRepository;
import jakarta.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service

public class QuizService {
    @Autowired
    private QuizRepository quizRepository;
    @Autowired
    private RestTemplate restTemplate;

    public QuizModel createQuiz(QuizModel quiz) {
        return quizRepository.save(quiz);
    }

    public List<QuizModel> getAllQuizzes() {
        return quizRepository.findAll();
    }

    public QuizModel getQuizById(Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Quiz not found with id: " + id));
    }

    public QuizModel updateQuiz(Long id, QuizModel quiz) {
        QuizModel existingQuiz = getQuizById(id);

        existingQuiz.setNumberOfQuestions(quiz.getNumberOfQuestions());
        existingQuiz.setQuizDate(quiz.getQuizDate());
        existingQuiz.setStartTime(quiz.getStartTime());
        existingQuiz.setEndTime(quiz.getEndTime());

        return quizRepository.save(existingQuiz);
    }

    public String removeById(Long id) {
        if (!quizRepository.existsById(id)) {
            throw new EntityNotFoundException("Quiz not found with id: " + id);
        }
        quizRepository.deleteById(id);
        return "Quiz has been seleted successfully";
    }
    public QuestionDTO getQuestionById(Long id) {
        String url = "http://localhost:8081/api/question/" + id;
        return restTemplate.getForObject(url, QuestionDTO.class);
    }
}