package com.example.readminegeneratorreport.repository;

import com.example.readminegeneratorreport.entity.Pattern;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatternRepository extends JpaRepository<Pattern, Long> {
}
