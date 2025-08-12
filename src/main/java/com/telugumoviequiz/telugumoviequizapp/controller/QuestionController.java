package com.telugumoviequiz.telugumoviequizapp.controller;

import com.telugumoviequiz.telugumoviequizapp.model.Question;
import com.telugumoviequiz.telugumoviequizapp.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allows all origins for development. For production, specify your frontend URL.
public class QuestionController {

    @Autowired
    private QuestionRepository questionRepository;

    // Endpoint to get questions by movie category (movieName)
    @GetMapping("/questions/category/{movieCategory}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String movieCategory) {
        // Log to console when this endpoint is hit
        System.out.println("Fetching questions for category: " + movieCategory + " from /api/questions/category/" + movieCategory);

        // Fetch all questions and filter by movieCategory in memory
        // This is done to avoid issues with dynamic queries needing indexes
        List<Question> allQuestions = questionRepository.findAll();
        List<Question> filteredQuestions = allQuestions.stream()
                .filter(q -> q.getMovieCategory() != null && q.getMovieCategory().equalsIgnoreCase(movieCategory))
                .collect(Collectors.toList());

        System.out.println("Found " + filteredQuestions.size() + " questions for category: " + movieCategory);
        return ResponseEntity.ok(filteredQuestions);
    }
}
