package com.abesec.questionService.service;

import com.abesec.questionService.model.QuestionModel;
import com.abesec.questionService.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepository questionRepository;

    public String createQuestion(QuestionModel ques) {
        questionRepository.save(ques);
        return "Question has been created successfully";
    }

    public List<QuestionModel> getAllQuestions() {
        return questionRepository.findAll();
    }

    public QuestionModel getQuestionById(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));
    }

    public String updateQuestion(Long id, QuestionModel ques) {
        QuestionModel existing = getQuestionById(id);
        existing.setQuestion(ques.getQuestion());
        existing.setOption1(ques.getOption1());
        existing.setOption2(ques.getOption2());
        existing.setOption3(ques.getOption3());
        existing.setOption4(ques.getOption4());
        existing.setAnswer(ques.getAnswer());
        questionRepository.save(existing); // ✅ explicitly save
        return "Question has been updated successfully";
    }

    public String deleteQuestionById(Long id) {
        if (!questionRepository.existsById(id)) {
            throw new RuntimeException("Question not found with id: " + id);
        }
        questionRepository.deleteById(id); // ✅ actually delete
        return "Question has been deleted successfully";
    }
}