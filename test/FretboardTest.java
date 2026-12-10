
import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.Test;

import components.Note;
import components.Position;
import components.Fretboard.Fretboard;
import components.Fretboard.Fretboard1;

/**
 * Tests for FretboardSecondary. FretboardTest
 *
 * @author Noah Rhea
 */
public class FretboardTest {

    static final int base = 20;
    static final Note[] stnd = { Note.E, Note.A, Note.D, Note.G, Note.B,
            Note.E };

    /*
     * Secondary Tests----------------------------------------------------------
     */

    @Test
    public final void testFindPositionsSingleStringNoFret() {
        Fretboard instrument = new Fretboard1(stnd, 0);
        List<Position> pos = instrument.findPositions(Note.A, 1);
        List<Position> ref = new ArrayList<>();
        ref.add(new Position(1, 0));
        assertEquals(ref, pos);
    }

    @Test
    public final void testFindPositionsSingleStringStandard() {
        Fretboard instrument = new Fretboard1(stnd, base);
        List<Position> pos = instrument.findPositions(Note.A, 3);
        List<Position> ref = new ArrayList<>();
        ref.add(new Position(3, 2));
        ref.add(new Position(3, 14));
        assertEquals(ref, pos);
    }

    @Test
    public final void testFindPositionsNoFret() {
        Fretboard instrument = new Fretboard1(stnd, 0);
        List<Position> pos = instrument.findPositions(Note.E);
        List<Position> ref = new ArrayList<>();
        ref.add(new Position(0, 0));
        ref.add(new Position(5, 0));
        assertEquals(ref, pos);
    }

    @Test
    public final void testFindPositionsStandard() {
        Fretboard instrument = new Fretboard1(stnd, base);
        List<Position> pos = instrument.findPositions(Note.E);
        List<Position> ref = new ArrayList<>();
        ref.add(new Position(0, 0));
        ref.add(new Position(0, 12));
        ref.add(new Position(1, 7));
        ref.add(new Position(1, 19));
        ref.add(new Position(2, 2));
        ref.add(new Position(2, 14));
        ref.add(new Position(3, 9));
        ref.add(new Position(4, 5));
        ref.add(new Position(4, 17));
        ref.add(new Position(5, 0));
        ref.add(new Position(5, 12));
        assertEquals(ref, pos);
    }

    @Test
    public final void testNoteAtStandard() {
        Fretboard instrument = new Fretboard1(stnd, base);
        Note ref = Note.A_SHARP;
        Note n = instrument.noteAt(3, 3);
        assertEquals(ref, n);
    }

    @Test
    public final void testNoteAtChangedNote() {
        Fretboard instrument = new Fretboard1(stnd, base);
        Note ref = Note.A_SHARP;
        Note n = instrument.noteAt(3, 3);
        assertEquals(ref, n);
        instrument.changeTuning(3, Note.A);
        ref = Note.C;
        n = instrument.noteAt(3, 3);
        assertEquals(ref, n);

    }

    @Test
    public final void testNoteAtPosStandard() {
        Fretboard instrument = new Fretboard1(stnd, base);
        Note ref = Note.A_SHARP;
        Position p = new Position(3, 3);
        Note n = instrument.noteAt(p);
        assertEquals(ref, n);
    }

    @Test
    public final void testNoteAtPosChangedNote() {
        Fretboard instrument = new Fretboard1(stnd, base);
        Note ref = Note.A_SHARP;
        Position p = new Position(3, 3);
        Note n = instrument.noteAt(p);
        assertEquals(ref, n);
        instrument.changeTuning(3, Note.A);
        ref = Note.C;
        n = instrument.noteAt(p);
        assertEquals(ref, n);
    }

    /*
     * Object Method Tests------------------------------------------------------
     */

    @Test
    public final void testToString() {
        Fretboard instrument = new Fretboard1(stnd, base);
        String ref = "Tuning: " + Arrays.toString(stnd) + ", Fret Count: "
                + base;
        assertEquals(ref, instrument.toString());
    }

    @Test
    public final void testEqualsFalse() {
        Fretboard instrument = new Fretboard1(stnd, base);
        Fretboard instrument2 = new Fretboard1(stnd, 1);
        assertEquals(false, instrument.equals(instrument2));
    }

    @Test
    public final void testEqualsTrue() {
        Fretboard instrument = new Fretboard1(stnd, base);
        Fretboard instrument2 = new Fretboard1(stnd, base);
        assertEquals(true, instrument.equals(instrument2));
    }

    @Test
    public final void testHashCode() {
        Fretboard instrument = new Fretboard1(stnd, base);
        int hash = instrument.hashCode();
        int hash2 = instrument.hashCode();
        assertEquals(hash, hash2);
    }
}
