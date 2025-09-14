package workoutplan.builder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;


public final class WorkoutPlan {
    private final int daysPerWeek;
    private final List<String> exercises;
    private final int durationMinutes;
    private final String goal;

    private WorkoutPlan(Builder builder) {
        this.daysPerWeek = builder.daysPerWeek;
        this.exercises = Collections.unmodifiableList(new ArrayList<>(builder.exercises));
        this.durationMinutes = builder.durationMinutes;
        this.goal = builder.goal;
    }

    public int getDaysPerWeek() {
        return daysPerWeek;
    }

    public List<String> getExercises() {
        return exercises;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getGoal() {
        return goal;
    }

    @Override
    public String toString() {
        return "WorkoutPlan:" +
                "\n Days per week: " + daysPerWeek +
                "\n Exercises: " + exercises +
                "\n Duration: " + durationMinutes + " minutes" +
                "\n Goal: " + goal;
    }


    public static class Builder {
        private int daysPerWeek;
        private List<String> exercises = new ArrayList<>();
        private int durationMinutes;
        private String goal;

        public Builder setDaysPerWeek(int days) {
            if (days < 1 || days > 7) {
                throw new IllegalArgumentException("Days per week must be between 1 and 7");
            }
            this.daysPerWeek = days;
            return this;
        }

        public Builder setExercises(List<String> exercises) {
            Objects.requireNonNull(exercises, "Exercises list cannot be null");
            this.exercises = new ArrayList<>(exercises);
            return this;
        }

        public Builder addExercise(String exercise) {
            Objects.requireNonNull(exercise, "Exercise cannot be null");
            this.exercises.add(exercise);
            return this;
        }

        public Builder setDurationMinutes(int minutes) {
            if (minutes <= 0) {
                throw new IllegalArgumentException("Duration must be positive");
            }
            this.durationMinutes = minutes;
            return this;
        }

        public Builder setGoal(String goal) {
            this.goal = Objects.requireNonNull(goal, "Goal cannot be null");
            return this;
        }

        private void validate() {
            if (daysPerWeek == 0) {
                throw new IllegalStateException("Days per week is required");
            }
            if (exercises.isEmpty()) {
                throw new IllegalStateException("At least one exercise required");
            }
            if (durationMinutes == 0) {
                throw new IllegalStateException("Duration is required");
            }
            if (goal == null || goal.isEmpty()) {
                throw new IllegalStateException("Goal is required");
            }
        }

        public WorkoutPlan build() {
            validate();
            return new WorkoutPlan(this);
        }
    }
}