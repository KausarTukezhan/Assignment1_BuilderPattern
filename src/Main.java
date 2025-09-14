package workoutplan.builder;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        WorkoutPlanDirector director = new WorkoutPlanDirector();

        printPlan("Beginner Plan", director.createBeginnerPlan());
        printPlan("Muscle Gain Plan", director.createMuscleGainPlan());
        printPlan("Upper Body Plan", director.createUpperBodyPlan());

        WorkoutPlan custom = createCustomPlan();
        printPlan("Custom Plan", custom);
    }

    private static void printPlan(String title, WorkoutPlan plan) {
        System.out.println(title);
        System.out.println(plan);
        System.out.println("/////////////////");
    }


    private static WorkoutPlan createCustomPlan() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Let's create your custom workout plan!");

        System.out.print("How many days per week do you want to train? ");
        int days = scanner.nextInt();
        scanner.nextLine();

        System.out.print("What is your training goal? ");
        String goal = scanner.nextLine();

        System.out.print("How long is each session (minutes)? ");
        int duration = scanner.nextInt();
        scanner.nextLine();

        System.out.print("How many exercises do you want to add? ");
        int exerciseCount = scanner.nextInt();
        scanner.nextLine();

        WorkoutPlan.Builder builder = new WorkoutPlan.Builder()
                .setDaysPerWeek(days)
                .setDurationMinutes(duration)
                .setGoal(goal);

        for (int i = 1; i <= exerciseCount; i++) {
            System.out.print("Enter exercise " + i + ": ");
            String exercise = scanner.nextLine();
            builder.addExercise(exercise);
        }

        scanner.close();
        return builder.build();
    }
}