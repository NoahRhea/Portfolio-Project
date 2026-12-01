import components.standard.Standard;

/**
 * Fretboard kernel component with primary methods.
 *
 */
public interface FretboardKernel extends Standard<Fretboard> {

    /**
     * Changes the tuning of {@code string} to note {@code n}.
     * @param string
     *              the {@code int} string to be changed.
     * @param n
     *              the {@code Note} n to be set as the tuning.
     * @updates this
     * @requires string exists and n is in Note[]??--FIX
     * DO I ADD ENUM AND POSITION CLASS?
     * @ensures 
     */
    public void changeTuning(int string, Note n);

    public int stringCount();

    public int fretCount();

    public Note tuningOf(int string);

}
