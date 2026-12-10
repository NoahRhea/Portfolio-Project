package components.Fretboard;

import components.Note;

/**
 * Fretboard kernel component with primary methods.
 *
 * @mathmodel type FretboardKernel is modeled by (tuning, frets)
 *
 * @initially <pre>
 * Default contructor: ensures this = ([E, A, D, G, B, E], 20)
 * </pre>
 *
 * @author Noah Rhea
 */
public interface FretboardKernel {

    /**
     * Changes the tuning of {@code string} to note {@code n}.
     *
     * @param string
     *            the {@code int} string to be changed.
     * @param n
     *            the {@code Note} n to be set as the tuning.
     * @updates this //clears, restores(default), replaces
     * @requires string != null && n != null
     * @ensures string != null && n != null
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
     * Retruns the open note of the {@code int} string.
     *
     * @param string
     *            the {@code int} string to check.
     * @return the {@code Note} of string.
     * @requires string >= 0 and string < this.stringCount()
     * @ensures string != null and a Note is returned
     */
    Note tuningOf(int string);

    /**
     * Returns the tuning of this.
     *
     * @return a {@code Note[]} of the tuning of this.
     * @requires this.tuning != null
     * @ensures Note[] contains the notes of each string
     */
    Note[] getTuning();

}
