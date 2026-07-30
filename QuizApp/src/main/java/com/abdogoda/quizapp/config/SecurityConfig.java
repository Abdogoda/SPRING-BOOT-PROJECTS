package com.abdogoda.quizapp.config;

import com.abdogoda.quizapp.services.UserDetailsServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(AbstractHttpConfigurer::disable)

            .authorizeHttpRequests(auth -> auth
                    // Admin endpoints
                    .requestMatchers(org.springframework.http.HttpMethod.POST, "/questions").hasRole("ADMIN")
                    .requestMatchers(org.springframework.http.HttpMethod.PUT, "/questions/**").hasRole("ADMIN")
                    .requestMatchers(org.springframework.http.HttpMethod.DELETE, "/questions/**").hasRole("ADMIN")

                    .requestMatchers(org.springframework.http.HttpMethod.POST, "/quizzes").hasRole("ADMIN")

                    // Public endpoints
                    .requestMatchers("/questions/**").permitAll()
                    .requestMatchers("/quizzes/**").permitAll()

                    .anyRequest().authenticated()
            )

            .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration) throws Exception {

        return configuration.getAuthenticationManager();
    }
}