package com.abdogoda.quizapp.services;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final InMemoryUserDetailsManager manager;

    public UserDetailsServiceImpl(PasswordEncoder encoder) {

        UserDetails admin = User.builder()
                .username("admin")
                .password(encoder.encode("123456"))
                .roles("ADMIN")
                .build();

        manager = new InMemoryUserDetailsManager(admin);
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        return manager.loadUserByUsername(username);
    }
}