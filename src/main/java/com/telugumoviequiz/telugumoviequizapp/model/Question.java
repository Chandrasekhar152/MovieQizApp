package com.telugumoviequiz.telugumoviequizapp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List; // To represent the options for this question

@Entity
@Table(name = "questions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long questionId;

    @ManyToOne // Many questions can belong to one movie
    @JoinColumn(name = "movie_id", nullable = false) // Foreign key column
    private Movie movie; // Reference to the Movie entity

    @Column(nullable = false, length = 500)
    private String questionText;

    @Column(name = "question_type")
    private String questionType = "multiple_choice"; // Default value

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Option> options; // One question can have many options

    // CascadeType.ALL: If a question is deleted, its options are also deleted.
    // FetchType.LAZY: Options are loaded only when explicitly accessed.
}