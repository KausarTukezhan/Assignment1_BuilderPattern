package workoutplan.builder;

import java.util.Arrays;


public class WorkoutPlanDirector {

    public WorkoutPlan createBeginnerPlan() {
        return new WorkoutPlan.Builder()
                .setDaysPerWeek(3)
                .setExercises(Arrays.asList(
                        "Push-ups (10 reps)",
                        "Bodyweight Squats (15 reps)",
                        "Plank (30 sec)",
                        "Walking Lunges (10 reps per leg)",
                        "Crunches (15 reps)"
                ))
                .setDurationMinutes(45)
                .setGoal("General Fitness")
                .build();
    }

    public WorkoutPlan createMuscleGainPlan() {
        return new WorkoutPlan.Builder()
                .setDaysPerWeek(3)
                .setExercises(Arrays.asList(
                        "Barbell Squats (4x8)",
                        "Hip Thrusts (4x12)",
                        "Glute Bridges (3x15)",
                        "Romanian Deadlifts (4x10)",
                        "Bulgarian Split Squats (3x12 each leg)",
                        "Lunges with Dumbbells (3x12 each leg)"
                ))
                .setDurationMinutes(120)
                .setGoal("Build Glutes & Muscle Strength")
                .build();
    }

    public WorkoutPlan createUpperBodyPlan() {
        return new WorkoutPlan.Builder()
                .setDaysPerWeek(4)
                .setExercises(Arrays.asList(
                        "Bench Press (4x8)",
                        "Pull-ups (3xMax)",
                        "Overhead Press (4x10)",
                        "Dumbbell Rows (3x12 each side)",
                        "Bicep Curls (3x12)",
                        "Tricep Dips (3x12)"
                ))
                .setDurationMinutes(120)
                .setGoal("Upper Body Strength & Muscle")
                .build();
    }
}
