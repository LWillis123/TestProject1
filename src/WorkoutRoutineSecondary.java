
public abstract class WorkoutRoutineSecondary implements WorkoutRoutine {

    @Override
    public final void advance() {
        assert this.currentPosition() < this
                .length() : "Violation of: currentPosition < length";

        this.setPosition(this.currentPosition() + 1);
    }

    @Override
    public final void previous() {
        assert this.currentPosition() > 0 : "Violation of: currenPosition > 0";

        this.setPosition(this.currentPosition() - 1);
    }

    @Override
    public final void restart() {
        this.setPosition(0);

    }

    @Override
    public final String currentExercise() {
        assert this.currentPosition() < this
                .length() : "Violation of: currentPosition < length";

        return this.exerciseAt(this.currentPosition());
    }

    @Override
    public final boolean isComplete() {

        return this.length() == this.currentPosition();
    }

    @Override
    public final int remainingExercises() {
        return this.length() - this.currentPosition();
    }

    @Override
    public final void swapExercises(int pos1, int pos2) {
        assert pos1 >= this.currentPosition()
                && pos1 < this.length() : "Violation of: valid pos1";
        assert pos2 >= this.currentPosition()
                && pos2 < this.length() : "Violation of: valid pos2";

        String exercise1 = this.exerciseAt(pos1);
        String exercise2 = this.exerciseAt(pos2);

        this.removeExercise(pos1);
        this.addExercise(pos1, exercise2);

        this.removeExercise(pos2);
        this.addExercise(pos2, exercise1);
    }

    @Override
    public final String toString() {
        StringBuilder result = new StringBuilder();

        result.append("Exercises: [");

        for (int i = 0; i < this.length(); i++) {
            result.append(this.exerciseAt(i));

            if (i < this.length() - 1) {
                result.append(", ");
            }
        }

        result.append("]");
        result.append("\nCurrent place: ");
        result.append(this.currentPosition());

        return result.toString();
    }

    @Override
    public final boolean equals(Object obj) {
        boolean equal = false;

        if (obj instanceof WorkoutRoutine) {
            WorkoutRoutine routine = (WorkoutRoutine) obj;

            equal = this.length() == routine.length()
                    && this.currentPosition() == routine.currentPosition();

            for (int i = 0; i < this.length() && equal; i++) {
                equal = this.exerciseAt(i).equals(routine.exerciseAt(i));
            }
        }
        return equal;

    }

    @Override
    public final int hashCode() {
        int hash = this.currentPosition();

        for (int i = 0; i < this.length(); i++) {
            hash += this.exerciseAt(i).hashCode();
        }

        return hash;
    }
}
