package com.abesec.quizService.repository;

import com.abesec.quizService.model.QuizModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizRepository extends JpaRepository<QuizModel,Long> {
}
