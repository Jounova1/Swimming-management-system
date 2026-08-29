package com.Swimetrics.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Swimetrics.model.Race;

public interface Racerepo extends JpaRepository<Race, Integer> {
 
    List<Race> findSwimmerByid(int id);;
}
