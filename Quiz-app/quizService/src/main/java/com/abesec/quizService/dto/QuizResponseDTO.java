package com.abesec.quizService.dto;

import com.abesec.quizService.model.QuizModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuizResponseDTO {
    private QuizModel quizModel;
    private QuestionDTO question;
}

