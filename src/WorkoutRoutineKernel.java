import components.standard.Standard;

/**
 * WorkoutRoutine kernel component with methods.
 *
 * @mathmodel WorkoutRoutine is modeled by an ordered sequence that has exercise
 *            names and their current positions
 *
 *
 * @constraint 0 <= currentPosition <= |exercises| every name of the exercises
 *             are non-null and not empty
 *
 * @initially An empty sequence with current position at 0.
 *
 *
 */

public interface WorkoutRoutineKernel extends Standard<WorkoutRoutine> {

    /**
     * Returns total number of exercises in their workout routine.
     *
     *
     * @return the number of exercises
     *
     * @ensures Length = |this.exercises|
     *
     *
     */
    int length();

    /**
     * Returns current position in their routine.
     *
     *
     * @return the current position
     *
     * @ensures currentPosition = this.currentPosition
     *
     *
     */
    int currentPosition();

    /**
     * Changes workout rotuine's position.
     *
     *
     * @param pos
     *            new position
     * @updates this
     * @requires 0 <= pos <= |this.exercises|
     *
     * @ensures this.currentPosition = pos and this.exercises = #this.exercises
     *
     *
     */
    void setPosition(int pos);

    /**
     * Returns the exercise at that specific position.
     *
     *
     * @param pos
     *            position of the exercise
     *
     * @return the exercise at the specific position
     * @requires 0 <= pos < |this.exercises|
     * @ensures exerciseAt = this.exercise[pos]
     *
     *
     */
    String exerciseAt(int pos);

    /**
     * Adds an exercise to that position
     *
     *
     * @param pos
     *            the position where to put the exercise
     * @param exercise
     *            the exercise to add
     * @updates this
     *
     * @requires this.currentPosition <= pos <= |this.exercises|
     * @ensures exercise is inserted at pos, keep the order of all of the
     *          exercises, this.currentPositon = #this.currentPosition
     *
     *
     */
    void addExercise(int pos, String exercise);

    /**
     * Removes an exercise at that position
     *
     * @param pos
     *            the removed exercise's position
     * @return the removed exercise
     * @updates this
     * @requires this.currentPosition <= pos < |this.exercises| exercise is not
     *           null or empty
     *
     * @ensures removeExercise = #this.exercises[pos] the exercise at pos is
     *          removed but the order of the rest stay the same,
     *          this.currentPosition = #this.currentPosition
     *
     *
     */
    String removeExercise(int pos);

}
