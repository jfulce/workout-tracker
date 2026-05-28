package com.johnfulce.workout_tracker;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Workout {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String date;

    public Workout() {}

    public Workout(String name, String date) {
        this.name = name;
        this.date = date;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getDate() { return date; }
}
