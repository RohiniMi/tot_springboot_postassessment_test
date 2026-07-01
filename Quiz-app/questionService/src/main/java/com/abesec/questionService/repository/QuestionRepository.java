package com.abesec.questionService.repository;

import com.abesec.questionService.model.QuestionModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<QuestionModel,Long>{
}
