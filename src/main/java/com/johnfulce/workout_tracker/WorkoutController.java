package com.johnfulce.workout_tracker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WorkoutController {

    @GetMapping("/workouts")
    public String getWorkouts() {
        return "Your workout API is working.";
    }
}
