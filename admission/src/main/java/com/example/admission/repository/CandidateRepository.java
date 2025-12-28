package com.example.admission.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.admission.model.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate, Integer> {
    boolean existsByEmail(String email);
}
