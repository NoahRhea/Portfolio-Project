import java.util.List;

import components.Note;
import components.Position;
import components.Fretboard.Fretboard;
import components.Fretboard.Fretboard1;

/**
 * Demonstraits how the Fretboard component can be used to adjust and traverse
 * the fretboard of an instrument and have access to each note across the
 * fretboard.
 *
 * @author Noah Rhea
 */
public final class FretboardUseTwo {

    private FretboardUseTwo() {

    }

    public static void main(String[] args) {
        Note[] tuning = { Note.E, Note.A, Note.D, Note.G, Note.B, Note.E };
        Fretboard myGuitar = new Fretboard1(tuning, 23);

        //I need to know what the note on the third fret of the third string is:
        Note n = myGuitar.noteAt(2, 3);
        System.out.println(n.toString());

        //I want to adjust the tuning on my guitar:
        myGuitar.changeTuning(0, Note.D); //Now its in Drop D

        //I want to find every position of Note G_FLAT on my guitar:
        List<Position> posGb = myGuitar.findPositions(Note.G_FLAT);
        System.out.println(posGb.toString());

        //I forgot how many frets are on my guitar. Lets Check:
        System.out.println(myGuitar.fretCount());
    }
}
