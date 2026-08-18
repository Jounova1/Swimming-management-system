package com.Swimetrics.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Swimetrics.model.Swimmer;

public interface Swimmerrepo extends JpaRepository<Swimmer, Integer> {
    
}
