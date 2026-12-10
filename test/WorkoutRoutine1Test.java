import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class WorkoutRoutine1Test {

    @Test
    public final void testConstructor() {
        WorkoutRoutine routine = new WorkoutRoutine1();

        assertEquals(0, routine.length());
        assertEquals(0, routine.currentPosition());
    }

    @Test
    public final void testNewInstance() {
        WorkoutRoutine routine = new WorkoutRoutine1();
        routine.addExercise(0, "Hack Squats");

        WorkoutRoutine newRoutine = routine.newInstance();

        assertEquals(0, newRoutine.length());
        assertEquals(0, newRoutine.currentPosition());
        assertEquals(1, routine.length());

    }

    @Test
    public final void testClear() {
        WorkoutRoutine routine = new WorkoutRoutine1();
        routine.addExercise(0, "Hack Squats");
        routine.advance();

        routine.clear();

        assertEquals(0, routine.length());
        assertEquals(0, routine.currentPosition());
    }

    @Test
    public final void testTransferFrom() {
        WorkoutRoutine routine1 = new WorkoutRoutine1();
        WorkoutRoutine routine2 = new WorkoutRoutine1();

        routine1.addExercise(0, "Hack Squats");
        routine1.advance();
        routine2.addExercise(0, "RDLs");

        routine2.transferFrom(routine1);

        assertEquals(0, routine1.length());
        assertEquals(0, routine1.currentPosition());

        assertEquals(1, routine2.length());
        assertEquals(1, routine2.currentPosition());

        assertEquals("Hack Squats", routine2.exerciseAt(0));

    }

    @Test
    public final void testAddExercise() {
        WorkoutRoutine routine = new WorkoutRoutine1();

        routine.addExercise(0, "Hack Squats");
        routine.addExercise(1, "RDLs");
        routine.addExercise(1, "Hip Thrusts");

        assertEquals(3, routine.length());
        assertEquals("Hack Squats", routine.exerciseAt(0));
        assertEquals("Hip Thrusts", routine.exerciseAt(1));
        assertEquals("RDLs", routine.exerciseAt(2));
        assertEquals(0, routine.currentPosition());

    }

    @Test
    public final void testPosition() {
        WorkoutRoutine routine = new WorkoutRoutine1();

        routine.addExercise(0, "Hack Squats");
        routine.addExercise(1, "RDLs");

        routine.setPosition(1);

        assertEquals(1, routine.currentPosition());
        assertEquals("RDLs", routine.currentExercise());

        routine.setPosition(2);

        assertEquals(2, routine.currentPosition());
    }

    @Test
    public final void testRemoveExercise() {
        WorkoutRoutine routine = new WorkoutRoutine1();

        routine.addExercise(0, "Hack Squats");
        routine.addExercise(1, "RDLs");

        assertEquals("Hack Squats", routine.removeExercise(0));
        assertEquals(1, routine.length());
        assertEquals("RDLs", routine.exerciseAt(0));
        assertEquals(0, routine.currentPosition());
    }
}