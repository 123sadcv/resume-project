package com.example.resumebuilder.config;

import com.example.resumebuilder.model.Resume;
import com.example.resumebuilder.repository.ResumeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner init(ResumeRepository repository) {
        return args -> {
            repository.save(new Resume("Jyothi Botta","jyothi@example.com","8121205290","Java Backend Developer with 3+ years", Arrays.asList("Java","Spring Boot","Hibernate")));
        };
    }
}
