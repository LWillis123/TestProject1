import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class WorkoutRoutineSecondaryTest {

    @Test
    public final void testToString() {
        WorkoutRoutine routine = new WorkoutRoutine1();
        routine.addExercise(0, "Hack Squats");

        assertEquals("Exercises: [Hack Squats]\nCurrent place: 0",
                routine.toString());
    }

    @Test
    public final void testEqualsAndHashCode() {

        WorkoutRoutine routine1 = new WorkoutRoutine1();
        WorkoutRoutine routine2 = new WorkoutRoutine1();

        routine1.addExercise(0, "Hack Squats");
        routine2.addExercise(0, "Hack Squats");

        assertEquals(true, routine1.equals(routine2));
        assertEquals(routine1.hashCode(), routine2.hashCode());

        routine2.advance();

        assertEquals(false, routine1.equals(routine2));

    }

    @Test
    public final void testRestart() {
        WorkoutRoutine routine = new WorkoutRoutine1();
        routine.addExercise(0, "Hack Squats");
        routine.advance();

        routine.restart();

        assertEquals(0, routine.currentPosition());
        assertEquals(1, routine.length());
        assertEquals("Hack Squats", routine.exerciseAt(0));

    }

    @Test
    public final void testSwapExercise() {
        WorkoutRoutine routine = new WorkoutRoutine1();
        routine.addExercise(0, "Hack Squats");
        routine.addExercise(1, "RDLs");

        routine.swapExercises(0, 1);

        assertEquals("RDLs", routine.exerciseAt(0));
        assertEquals("Hack Squats", routine.exerciseAt(1));
        assertEquals(2, routine.length());
        assertEquals(0, routine.currentPosition());

    }

    @Test
    public final void testProgress() {
        WorkoutRoutine routine = new WorkoutRoutine1();
        routine.addExercise(0, "Hack Squats");

        assertEquals("Hack Squats", routine.currentExercise());

        routine.advance();

        assertEquals(1, routine.currentPosition());
        assertEquals(0, routine.remainingExercises());
        assertEquals(true, routine.isComplete());

        routine.previous();

        assertEquals(0, routine.currentPosition());
        assertEquals(false, routine.isComplete());
    }

}
