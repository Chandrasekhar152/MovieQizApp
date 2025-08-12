package com.telugumoviequiz.telugumoviequizapp.repository;

import com.telugumoviequiz.telugumoviequizapp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    // Custom query to find questions by movie
    List<Question> findByMovie_MovieId(Long movieId);
}