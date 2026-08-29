package com.Swimetrics.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "split")
public class Split {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int distanceMeters;

    private double elapsedTimeSeconds;

    private double splitTimeSeconds;

    @ManyToOne
    @JoinColumn(name = "race_id")
    private Race race;

    public Split() {
    }

    public Split(int distanceMeters,
                 double elapsedTimeSeconds,
                 double splitTimeSeconds) {

        this.distanceMeters = distanceMeters;
        this.elapsedTimeSeconds = elapsedTimeSeconds;
        this.splitTimeSeconds = splitTimeSeconds;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getDistanceMeters() {
        return distanceMeters;
    }

    public void setDistanceMeters(int distanceMeters) {
        this.distanceMeters = distanceMeters;
    }

    public double getElapsedTimeSeconds() {
        return elapsedTimeSeconds;
    }

    public void setElapsedTimeSeconds(double elapsedTimeSeconds) {
        this.elapsedTimeSeconds = elapsedTimeSeconds;
    }

    public double getSplitTimeSeconds() {
        return splitTimeSeconds;
    }

    public void setSplitTimeSeconds(double splitTimeSeconds) {
        this.splitTimeSeconds = splitTimeSeconds;
    }

    public Race getRace() {
        return race;
    }

    public void setRace(Race race) {
        this.race = race;
    }
}