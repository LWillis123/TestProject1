public class Workout {

    public static void main(String[] args) {
        WorkoutRoutine routine = new WorkoutRoutine1();

        //Exercise 1
        routine.addExercise(0, "Hack Squats");
        //Exercise 2
        routine.addExercise(1, "RDLs");
        //Exercise 3
        routine.addExercise(2, "Hip Thrusts");

        while (!routine.isComplete()) {
            System.out.println("Currently doing: " + routine.currentExercise());

            routine.advance();

            System.out
                    .println("Exercises left: " + routine.remainingExercises());

        }

        System.out.println("You finished your full workout, yippie!");
    }
}
