package components.Fretboard;

import components.Note;

/**
 * {@code Fretboard} represented as an {@code array} of Notes representing the
 * open strings, and an {@code int} number of frets.
 *
 * @convention this.tuning is not null and this.tuning.length >= 1 and no Note
 *             in this.tuning in null and this.frets >= 0.
 * @correspondance this = (this.tuning, this.frets). Note array of strings is
 *                 orderd from low to high string (Top to bottom on guitar).
 *
 * @author Noah Rhea
 */
public class Fretboard1 extends FretboardSecondary {

    /*
     * Constants----------------------------------------------------------------
     */

    /** Standard tuning of a six-string guitar. */
    private static final Note[] STANDARD_TUNING = { Note.E, Note.A, Note.D,
            Note.G, Note.B, Note.E };
    /** Base number of frets for no-argument constructor. */
    private static final int BASE_FRET = 20;

    /** The tuning of Fretboard1 component. */
    private Note[] tuning;
    /** The number of frets of Fretboard1 component. */
    private int frets;

    /*
     * Constructors-------------------------------------------------------------
     */

    /**
     * No argument constructor.
     */
    public Fretboard1() {
        this(STANDARD_TUNING, BASE_FRET);
    }

    /**
     * Argument constructor with tuning and frets as arguments.
     *
     * @param tuning
     *            open note of each string
     * @param frets
     *            number of frets
     * @requires tuning.length > 0 and frets > 0
     */
    public Fretboard1(Note[] tuning, int frets) {
        assert tuning.length > 0 : "Violation of: at least one string.";
        assert frets >= 0 : "Violation of: at least one fret.";

        this.tuning = tuning.clone(); //use clone because ailiasing.
        this.frets = frets;
    }

    /*
     * Kernel Methods-----------------------------------------------------------
     */

    @Override
    public final void changeTuning(int string, Note n) {
        assert (string <= this.stringCount())
                && (string >= 0) : "Violation of: String do es not exist.";
        Note[] currTuning = this.tuning;
        currTuning[string] = n;
        this.tuning = currTuning;
    }

    @Override
    public final int stringCount() {
        return this.tuning.length;
    }

    @Override
    public final int fretCount() {
        return this.frets;
    }

    @Override
    public final Note tuningOf(int string) {
        assert (string <= this.stringCount())
                && (string >= 0) : "Violation of: String does not exist.";
        Note n = this.tuning[string];
        return n;
    }

    @Override
    public final Note[] getTuning() {
        return this.tuning;
    }
}
