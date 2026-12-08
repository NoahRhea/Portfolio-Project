import components.standard.Standard;

/**
 * Fretboard kernel component with primary methods. what do i put here?
 */
public interface FretboardKernel extends Standard<Fretboard> {

    /**
     * Changes the tuning of {@code string} to note {@code n}.
     *
     * @param string
     *            the {@code int} string to be changed.
     * @param n
     *            the {@code Note} n to be set as the tuning.
     * @updates this //clears, restores(default), replaces
     * @requires string != null && n != null
     * @ensures string != null && n != null //EVERYTHING NEEDS ENSURES
     */
    void changeTuning(int string, Note n);

    /**
     * Counts and returns the number of strings.
     * 
     * @return number of strings.
     * @ensures this.stringCount() returns a positive integer.
     */
    int stringCount();

    /**
     * Counts and returns number of Frets.
     * 
     * @return number of frets.
     * @ensures this.fretCount() returns a positive integer.
     */
    int fretCount();

    /**
     * @param string
     *            the {@code int} string to check.
     * @return the {@code Note} of string.
     * @requires string >= 0 and string < this.stringCount()
     * @ensures string != null and a Note is returned
     */
    Note tuningOf(int string);

}
