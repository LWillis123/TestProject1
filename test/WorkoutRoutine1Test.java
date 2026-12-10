import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class WorkoutRoutine1Test {

    @Test
    public final void testConstructor() {
        WorkoutRoutine routine = new WorkoutRoutine1();

        assertEquals(0, routine.length());
        assertEquals(0, routine.currentPosition());
    }

}
