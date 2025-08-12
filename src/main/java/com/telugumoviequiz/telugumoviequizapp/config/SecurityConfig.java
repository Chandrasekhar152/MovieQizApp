package com.telugumoviequiz.telugumoviequizapp.config;

import com.telugumoviequiz.telugumoviequizapp.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // This method is no longer deprecated in modern Spring Security.
    // Annotation @SuppressWarnings("deprecation") is not needed here.
    @Bean
    public DaoAuthenticationProvider authenticationProvider(UserService userService) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @SuppressWarnings("removal") // For legacy authorization method if using older Spring Security versions
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Generally disable for REST APIs, but re-enable for production web apps
            .authorizeHttpRequests(authorize -> authorize
                .requestMatchers(
                    // Publicly accessible paths (no authentication required)
                    AntPathRequestMatcher.antMatcher("/api/auth/**"),         // For /api/auth/register and /api/auth/login
                    AntPathRequestMatcher.antMatcher("/"),                    // Root URL
                    AntPathRequestMatcher.antMatcher("/index.html"),          // Main HTML page
                    AntPathRequestMatcher.antMatcher("/login.html"),          // Login page
                    AntPathRequestMatcher.antMatcher("/register.html"),       // Registration page
                    AntPathRequestMatcher.antMatcher("/css/**"),              // CSS files
                    AntPathRequestMatcher.antMatcher("/js/**"),               // JavaScript files
                    AntPathRequestMatcher.antMatcher("/images/**"),           // Image files
                    AntPathRequestMatcher.antMatcher("/webjars/**"),          // Webjars (if used)
                    AntPathRequestMatcher.antMatcher("/error")                // Error page
                    // If you want movie list to be visible without login:
                    // AntPathRequestMatcher.antMatcher("/api/movies/**")
                ).permitAll()
                .anyRequest().authenticated() // All other requests require authentication
            )
            .formLogin(form -> form
                .loginPage("/login.html")         // Specifies the custom login page URL
                .loginProcessingUrl("/login")     // The URL where the login form POSTs its data
                .defaultSuccessUrl("/", true)     // Redirect to root ("/") after successful login
                .failureUrl("/login.html?error")  // Redirect back to login page on failure with an error param
                .permitAll()                      // Allow everyone to access the login form
            )
            .logout(logout -> logout
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout")) // URL to trigger logout
                .logoutSuccessUrl("/login.html?logout")                     // Redirect after successful logout
                .permitAll()                                                // Allow everyone to logout
            );
        return http.build();
    }
}