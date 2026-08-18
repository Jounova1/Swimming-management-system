package com.Swimetrics.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Race {
    
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    private String event;
    private double time;
    private LocalDate date;
    private String valuePath;
    

   
    public Race() {
    }

    public Race(String event, double time, LocalDate date, Swimmer swimmer) {
        this.event = event;
        this.time = time;
        this.date = date;
        this.valuePath = valuePath;
    }

 
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEvent() {
        return event;
    }

    public void setEvent(String event) {
        this.event = event;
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
}
