package com.example.blog.config;

import com.example.blog.domin.entity.User;
import com.example.blog.domin.repositories.UserRepsirory;
import com.example.blog.domin.servies.AuthenticationService; // adjust to your own package / spelling
import com.example.blog.security.BlogUserDetailsService;
import com.example.blog.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class SecurityConfig {

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(AuthenticationService authenticationService) {
        return new JwtAuthenticationFilter(authenticationService);
    }

    // DEV ONLY: creates a test user on startup if it doesn't exist yet
    @Bean
    public UserDetailsService userDetailsService(UserRepsirory userRepository,
                                                 PasswordEncoder passwordEncoder,
                                                 @Value("${blog.dev-user.email:}") String email,
                                                 @Value("${blog.dev-user.password:}") String password) {
        BlogUserDetailsService blogUserDetailsService = new BlogUserDetailsService(userRepository);

        if (email.isBlank() != password.isBlank()) {
            throw new IllegalStateException("Both DEV_USER_EMAIL and DEV_USER_PASSWORD must be set together");
        }
        if (!email.isBlank()) {
            userRepository.findByEmail(email).orElseGet(() -> {
                User newUser = User.builder()
                        .name("Test User")
                        .email(email)
                        .Password(passwordEncoder.encode(password))
                        .build();
                return userRepository.save(newUser);
            });
        }

        return blogUserDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // login must be public, otherwise nobody can ever get a token
                        .requestMatchers(HttpMethod.POST, "/api/v1/auth/login").permitAll()
                        // drafts BEFORE posts/** (first matching rule wins)
                        .requestMatchers(HttpMethod.GET, "/api/v1/posts/drafts").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/v1/posts/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/categories/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/tags/**").permitAll()
                        .anyRequest().authenticated()
                )
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // our JWT filter runs before Spring's default login filter
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}