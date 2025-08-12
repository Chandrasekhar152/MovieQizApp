// src/main/java/com/telugumoviequiz/telugumoviequizapp/dto/QuestionDTO.java
package com.telugumoviequiz.telugumoviequizapp.service;

// This class is a Data Transfer Object (DTO).
// Its purpose is to define the structure of the data that will be sent from your backend
// to the frontend (your quiz.html).
// Crucially, it EXCLUDES sensitive information like the correct answer.

public class QuestionDTO {
    private String id;
    private String questionText;
    private String optionA;
    private String optionB; 
    private String optionC;
    private String optionD;
    private String movieCategory; // The category (movie title) this question belongs to

    // Constructor to easily create a QuestionDTO from a Question entity
    // This constructor now correctly matches the 7 String arguments used in QuestionService
    public QuestionDTO(String id, String questionText, String optionA, String optionB, String optionC, String optionD, String movieCategory) {
        this.id = id;
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.movieCategory = movieCategory;
    }

    // Getters for all fields (no setters, as this DTO is generally read-only from frontend perspective)
    public String getId() {
        return id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getOptionA() {
        return optionA;
    }

    public String getOptionB() {
        return optionB;
    }

    public String getOptionC() {
        return optionC;
    }

    public String getOptionD() {
        return optionD;
    }

    public String getMovieCategory() {
        return movieCategory;
    }
}
