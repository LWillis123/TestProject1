import components.sequence.Sequence;
import components.sequence.Sequence1L;

/**
 *
 * Kernel implementation of WorkoutRoutie.
 *
 * @convention $this.exercises if not null 0 <= $this.currentPosition <=
 *             $this.exercises.length() and all exercise names are not null or
 *             empty
 *
 * @correspondence this.exercises = $this.exercises amd this.currentPosition =
 *                 $this.currentPosition
 *
 */

public class WorkoutRoutine1 extends WorkoutRoutineSecondary {

    private Sequence<String> exercises;
    private int currentPosition;

    /**
     *
     * Creates new initial representation
     *
     *
     */
    private void createNewRep() {
        this.exercises = new Sequence1L<String>();
        this.currentPosition = 0;

    }

    /**
     * Default constructor.
     */
    public WorkoutRoutine1() {
        this.createNewRep();
    }

}

@Override
public final WorkoutRoutine newInstance() {
    return new WorkoutRoutine1();
}
