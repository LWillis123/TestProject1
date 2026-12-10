public interface WorkoutRoutine extends WorkoutRoutineKernel {

    /**
     *
     * Finishes current exercises then moves on to the next position.
     *
     * @updates this
     * @requires this.currentPositon < |this.exercises|
     *
     * @ensures this.currentPosition = #this.currentPosition +1 this.exercises =
     *          #this.exercises
     *
     *
     */
    void advance();

    /**
     *
     * Returns to previous exercise in the routine.
     *
     * @updates this
     * @requires this.currentPosition > 0
     *
     * @ensures this.currentPosition = #this.currentPosition -1 this.exercises =
     *          #this.exercises
     *
     *
     */

    void previous();

    /**
     *
     * Restarts the entire routine from the beginning.
     *
     * @updates this
     *
     * @ensures this.currentPosition = 0 this.exercises = #this.exercises
     *
     *
     */
    void restart();

    /**
     *
     * Gives the name of the current exercise.
     *
     * @return the current exercise
     * @requires this.currentPositon < |this.exercises|
     *
     * @ensures currentExercise = this.exercises[this.currentPosition]
     *
     *
     */
    String currentExercise();

    /**
     *
     * Tells if the workout is fully done
     *
     * @return true IF the workout is done and false if not
     *
     * @ensures isComplete = (this.currentPosition = |this.exercise|)
     *
     *
     */
    boolean isComplete();

    /**
     *
     * Returns the number of exercises that are left.
     *
     * @return the number of remaining exercises
     *
     * @ensures remainingExercises = |this.exercises| - this.currentPosition
     *
     *
     */
    int remainingExercises();

    /**
     *
     * Swaps two exercises in the routine
     *
     * @param pos1
     *            the position of the 1st exercise
     * @param pos2
     *            the position of the 2nd exercise
     * @updates this
     * @requires this.currentPosition <= pos1 < | this.exercises|
     *           this.currentPosition <= pos2 < | thiis.exercises|
     *
     * @ensures the exercises in both positions are swapped and the rest stay
     *          the same this.currentPosition = #this.currentPosition
     *
     */
    void swapExercises(int pos1, int pos2);
}
