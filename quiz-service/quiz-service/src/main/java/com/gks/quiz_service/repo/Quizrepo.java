package com.gks.quiz_service.repo;

import com.gks.quiz_service.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Quizrepo extends JpaRepository<Quiz, Integer> {
}
