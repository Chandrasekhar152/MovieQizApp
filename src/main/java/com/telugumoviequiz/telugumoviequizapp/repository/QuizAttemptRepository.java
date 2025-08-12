package com.telugumoviequiz.telugumoviequizapp.repository;

import com.telugumoviequiz.telugumoviequizapp.model.QuizAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizAttemptRepository extends JpaRepository<QuizAttempt, Long> {
    // Custom query to find quiz attempts by user's ID
    List<QuizAttempt> findByUser_Id(Long userId); // Should be 'Id', not 'UserId'

    // Custom query to find quiz attempts by movie's ID
    List<QuizAttempt> findByMovie_Id(Long movieId); // Should be 'Id', not 'MovieId'

    // Custom query to find quiz attempts by user's ID and movie's ID
    List<QuizAttempt> findByUser_IdAndMovie_Id(Long userId, Long movieId); // Should be 'Id', not 'UserId' and 'Id', not 'MovieId'
}