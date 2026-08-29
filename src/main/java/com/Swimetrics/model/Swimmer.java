package com.Swimetrics.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "swimmer")
public class Swimmer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private int id;

    @NotNull(message = "First name cannot be null")
    private String firstname;

    @NotNull(message = "Last name cannot be null")
    private String lastname;

    @NotNull(message = "Team name cannot be null")
    private String team;

    @NotNull(message = "Phone number cannot be null")
    private String phonenum;

    @NotNull(message = "Email cannot be null")
    @Email(message = "Email should be valid")
    private String email;
    
    private String specialization;
    
    private String type;

    private int age;

    public Swimmer() {
    }

    public Swimmer( String firstname, String lastname, String team, String phonenum, String email, String specialization, String type, int age) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.team = team;
        this.phonenum = phonenum;
        this.email = email;
        this.specialization = specialization;
        this.type = type;
        this.age = age;
        this.specialization = specialization;
    }
    
    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public String getPhonenum() {
        return phonenum;
    }

    public void setPhonenum(String phonenum) {
        this.phonenum = phonenum;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

      public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getId() {
    return id;
}

public void setId(int id) {
    this.id = id;
}
}
