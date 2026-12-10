
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.Note;
import components.Fretboard.Fretboard;
import components.Fretboard.Fretboard1;

/**
 * Tests for Fretboard1 Methods. Fretboard1Test
 *
 * @author Noah Rhea
 */
public class Fretboard1Test {
    /** Constant fret number. */
    static final int base = 20;
    /** constant tuning. */
    static final Note[] stnd = { Note.E, Note.A, Note.D, Note.G, Note.B,
            Note.E };

    /*
     * Constructor Tests--------------------------------------------------------
     */

    @Test
    public final void testDefaultConstructor() {
        Fretboard guitar = new Fretboard1();
        assertEquals(6, guitar.stringCount());
        assertEquals(20, guitar.fretCount());
        assertEquals(Note.E, guitar.tuningOf(0));
        assertEquals(Note.A, guitar.tuningOf(1));
        assertEquals(Note.D, guitar.tuningOf(2));
        assertEquals(Note.G, guitar.tuningOf(3));
        assertEquals(Note.B, guitar.tuningOf(4));
        assertEquals(Note.E, guitar.tuningOf(5));
    }

    @Test
    public final void testArgConstructor() {
        Note[] tuning = { Note.D, Note.C, Note.B, Note.G, Note.A };
        int frets = 45;
        Fretboard instrument = new Fretboard1(tuning, frets);
        assertEquals(5, instrument.stringCount());
        assertEquals(45, instrument.fretCount());
        assertEquals(Note.D, instrument.tuningOf(0));
        assertEquals(Note.C, instrument.tuningOf(1));
        assertEquals(Note.B, instrument.tuningOf(2));
        assertEquals(Note.G, instrument.tuningOf(3));
        assertEquals(Note.A, instrument.tuningOf(4));
    }

    @Test
    public final void testSmallestFretboard() {
        Note[] tuning = { Note.F };
        int frets = 0;
        Fretboard instrument = new Fretboard1(tuning, frets);
        assertEquals(1, instrument.stringCount());
        assertEquals(0, instrument.fretCount());
    }

    /*
     * Kernel Tests-------------------------------------------------------------
     */

    @Test
    public final void testChangeTuningFirstString() {
        Fretboard instrument = new Fretboard1(stnd, base);
        instrument.changeTuning(0, Note.G_FLAT);
        assertEquals(Note.G_FLAT, instrument.tuningOf(0));
        Note[] ref = { Note.G_FLAT, Note.A, Note.D, Note.G, Note.B, Note.E };
        assertArrayEquals(ref, instrument.getTuning());
    }

    @Test
    public final void testChangeTuningLastString() {
        Fretboard instrument = new Fretboard1(stnd, base);
        instrument.changeTuning(5, Note.G_FLAT);
        assertEquals(Note.G_FLAT, instrument.tuningOf(5));
        Note[] ref = { Note.E, Note.A, Note.D, Note.G, Note.B, Note.G_FLAT };
        assertArrayEquals(ref, instrument.getTuning());
    }

    @Test
    public final void testChangeTuningWithSameNote() {
        Fretboard instrument = new Fretboard1(stnd, base);
        instrument.changeTuning(2, Note.D);
        assertEquals(Note.D, instrument.tuningOf(2));
        assertArrayEquals(stnd, instrument.getTuning());
    }

    @Test
    public final void testStringCountSmallest() {
        Note[] a = { Note.A };
        Fretboard instrument = new Fretboard1(a, base);
        assertEquals(1, instrument.stringCount());
    }

    @Test
    public final void testStringCountStandard() {
        Fretboard instrument = new Fretboard1(stnd, base);
        assertEquals(6, instrument.stringCount());
    }

    @Test
    public final void testFretCountSmallest() {
        Fretboard instrument = new Fretboard1(stnd, 0);
        assertEquals(0, instrument.fretCount());
    }

    @Test
    public final void testFretCountLarge() {
        Fretboard instrument = new Fretboard1(stnd, 101123);
        assertEquals(101123, instrument.fretCount());
    }

    @Test
    public final void testFretCountStandard() {
        Fretboard instrument = new Fretboard1(stnd, base);
        assertEquals(base, instrument.fretCount());
    }

    @Test
    public final void testTuningOfSingleString() {
        Note[] a = { Note.A };
        Fretboard instrument = new Fretboard1(a, base);
        assertEquals(Note.A, instrument.tuningOf(0));
    }

    @Test
    public final void testTuningOfMultiStrings() {
        Fretboard instrument = new Fretboard1(stnd, base);
        assertEquals(Note.A, instrument.tuningOf(1));
        assertEquals(Note.G, instrument.tuningOf(3));
    }

    @Test
    public final void testTuningOfChangedString() {
        Fretboard instrument = new Fretboard1(stnd, base);
        assertEquals(Note.A, instrument.tuningOf(1));
        instrument.changeTuning(1, Note.A_FLAT);
        assertEquals(Note.A_FLAT, instrument.tuningOf(1));
    }

    @Test
    public final void testGetTuningSmall() {
        Note[] a = { Note.A };
        Fretboard instrument = new Fretboard1(a, base);
        assertArrayEquals(a, instrument.getTuning());
    }

    @Test
    public final void testGetTuningStandard() {
        Fretboard instrument = new Fretboard1(stnd, base);
        assertArrayEquals(stnd, instrument.getTuning());
    }

}
