package com.Swimetrics.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
@Entity
public class Race {
    
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private int id;

    @NotNull
        private String distance;

    @NotNull
        private double time;

    @NotNull
        private LocalDate date;
        
    @NotNull
        private String valuePath;
    
    @ManyToOne
    @JoinColumn(name = "swimmer_id")
    private Swimmer swimmer;


   
    public Race() {
    }

    public Race(String distance, double time, LocalDate date, String valuePath) {
        this.distance = distance;
        this.time = time;
        this.date = date;
        this.valuePath = valuePath;
    }

 
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDistance() {
        return distance;
    }

    public void setDistance(String distance) {
        this.distance = distance;
    }

    public double getTime() {
        return time;
    }

    public void setTime(double time) {
        this.time = time;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getValuePath() {
        return valuePath;
    }

    public void setValuePath(String valuePath) {
        this.valuePath = valuePath;
    }

    public Swimmer getSwimmer() {
    return swimmer;
    }

    public void setSwimmer(Swimmer swimmer) {
         this.swimmer = swimmer;
    }
}
