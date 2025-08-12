package com.telugumoviequiz.telugumoviequizapp.model;

import jakarta.persistence.*;
import lombok.Data; // Assuming you have Lombok
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.Collection; // For roles if you add them

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users") // Renamed to 'users' to avoid conflicts with 'user' keyword in some DBs
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(unique = true, nullable = false) // Added email based on your error
    private String email;

    // You can add roles here if needed
    // @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    // @JoinTable(name = "users_roles",
    //            joinColumns = @JoinColumn(name = "user_id"),
    //            inverseJoinColumns = @JoinColumn(name = "role_id"))
    // private Collection<Role> roles;
}