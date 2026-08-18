package com.Swimetrics.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Swimetrics.model.Race;

public interface Racerepo extends JpaRepository<Race, Integer> {
    
}
