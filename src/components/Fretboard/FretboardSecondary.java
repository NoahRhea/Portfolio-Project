package components.Fretboard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import components.Note;
import components.Position;

/**
 * Secondary methods for {@code Fretboard} component.
 *
 * @author Noah Rhea
 */
public abstract class FretboardSecondary implements Fretboard {

    /*
     * Constants----------------------------------------------------------------
     */

    /**
     * Number of Notes in Note enum.
     */
    private static final int OCTAVE = 12;

    /*
     * Public Members-----------------------------------------------------------
     */

    /*
     * Common Methods (From Object)---------------------------------------------
     */

    @Override
    public final String toString() {
        Note[] tuning = this.getTuning();
        String frets = Integer.toString(this.fretCount());
        return "Tuning: " + Arrays.toString(tuning) + ", Fret Count: " + frets;
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        Fretboard f = (Fretboard) o;

        if (f.fretCount() != this.fretCount()) {
            return false;
        }

        Note[] tune1 = this.getTuning();
        Note[] tune2 = this.getTuning();
        if (tune1 != tune2) {
            return false;
        }

        return true;
    }

    @Override
    public final int hashCode() {
        int result = 31 * (this.fretCount() + this.stringCount());

        return result;
    }

    /*
     * Other Non-Kernel Methods-------------------------------------------------
     */

    @Override
    public final List<Position> findPositions(Note n, int string) {
        assert (string <= this.stringCount())
                && (string >= 0) : "Violation of: String do es not exist.";
        List<Position> result = new ArrayList<>();
        //get string tuning
        Note tuning = this.tuningOf(string);
        //find notes
        for (int i = 0; i <= this.fretCount(); i++) { //for each fret
            //ordinal of current note
            int currNote = (i + tuning.ordinal()) % OCTAVE;
            //if notes match, record position and add to list.
            if (n == Note.values()[currNote]) {
                Position p = new Position(string, i);
                result.add(p);
            }

        }
        return result;
    }

    @Override
    public final List<Position> findPositions(Note n) {
        List<Position> result = new ArrayList<>();
        //get string tuning

        //find notes
        for (int j = 0; j < this.stringCount(); j++) { //for each string.
            Note tuning = this.tuningOf(j); //get tuning of string.
            for (int i = 0; i <= this.fretCount(); i++) { //for each fret.
                //ordinal of current note
                int currNote = (i + tuning.ordinal()) % OCTAVE;
                //if notes match, record position and add to list.
                if (n == Note.values()[currNote]) {
                    Position p = new Position(j, i);
                    result.add(p);
                }
            }
        }
        return result;
    }

    @Override
    public final Note noteAt(int string, int fret) {
        assert (fret <= this.fretCount())
                && (fret >= 0) : "Violation of: Fret does not exist.";
        assert (string <= this.stringCount())
                && (string >= 0) : "Violation of: String does not exist.";
        Note n = this.tuningOf(string); //returns string tuning
        int pos = n.ordinal(); //position in Note enum of base note
        pos += fret; // pos is original position of note + fret number
        pos = pos % OCTAVE; //pos is enum ordinal value of Note
        n = Note.values()[pos]; //sets n to the correct note
        return n;
    }

    @Override
    public final Note noteAt(Position pos) {
        assert (pos.fret() <= this.fretCount())
                && (pos.fret() >= 0) : "Violation of: Fret does not exist";
        assert pos.string() <= this.stringCount()
                && (pos.string() >= 0) : "Violation of: String does not exist";
        Note n = this.tuningOf(pos.string()); //returns string tun
        int posNote = n.ordinal(); //position in Note enum of base note
        posNote += pos.fret(); // posNote is original position of note + fret number
        posNote = posNote % OCTAVE; //posNote is enum ordinal value of Note
        n = Note.values()[posNote]; //sets n to the correct note
        return n;
    }
}
