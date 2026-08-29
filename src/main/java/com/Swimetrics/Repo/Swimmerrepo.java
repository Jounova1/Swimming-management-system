package com.Swimetrics.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Swimetrics.model.Swimmer;

public interface Swimmerrepo extends JpaRepository<Swimmer, Integer> {
    
    public List <Swimmer> findByFirstnameContainingIgnoreCaseOrTeamContainingIgnoreCaseOrSpecializationContainingIgnoreCase(String firstname, String team, String specialization);
}
