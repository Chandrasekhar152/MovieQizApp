package com.telugumoviequiz.telugumoviequizapp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "options")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Option {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long optionId;

    @ManyToOne // Many options can belong to one question
    @JoinColumn(name = "question_id", nullable = false) // Foreign key column
    private Question question; // Reference to the Question entity

    @Column(nullable = false, length = 255)
    private String optionText;

    @Column(nullable = false)
    private Boolean isCorrect; // Stores true if this is the correct answer
}