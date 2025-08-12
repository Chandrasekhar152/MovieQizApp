package com.telugumoviequiz.telugumoviequizapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "movie")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // <--- ENSURE THIS IS 'id'

    private String title;
    private Integer releaseYear;
    private String director;
    private String posterUrl;

    // Ensure any manually written getters/setters for the ID field
    // are for 'id', e.g., getId(), setId().
    // If using Lombok's @Data, it handles this automatically.
}