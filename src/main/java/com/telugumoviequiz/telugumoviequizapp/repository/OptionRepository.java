package com.telugumoviequiz.telugumoviequizapp.repository;

import com.telugumoviequiz.telugumoviequizapp.model.Option;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OptionRepository extends JpaRepository<Option, Long> {
    // Custom query to find options by question
    List<Option> findByQuestion_QuestionId(Long questionId);
}