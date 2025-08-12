package com.telugumoviequiz.telugumoviequizapp.model;

/**
 * Defines the enumeration of roles available in the application.
 * These are used for type safety and to represent distinct user permissions.
 *
 * Each enum constant (e.g., ROLE_USER) inherently represents a unique instance
 * and its name can be retrieved using .name() method (e.g., ERole.ROLE_USER.name() returns "ROLE_USER").
 */
public enum ERole {
    ROLE_USER,          // Standard user role with basic access
    ROLE_ADMIN,         // Administrator role with full system privileges
    ROLE_QUIZ_CREATOR   // Role for users specifically allowed to create, edit, and manage quizzes
}
