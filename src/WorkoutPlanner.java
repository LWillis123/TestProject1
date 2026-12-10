public class WorkoutPlanner {

    public static void main(String[] args) {
        WorkoutRoutine routine = new WorkoutRoutine1();

        routine.addExercise(0, "Hack Squats");
        routine.addExercise(1, "RDLs");
        routine.addExercise(2, "Leg Extensions");

        System.out.println("Original routine: ");
        System.out.println(routine);

        routine.removeExercise(2);
        routine.addExercise(2, "Hip Thrusts");

        routine.swapExercises(0, 1);

        System.out.println("Updated routine: ");
        System.out.println(routine);
    }
    // leg extensions turn into hip thrusts
}
