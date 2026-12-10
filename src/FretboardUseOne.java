import java.util.Random;
import java.util.Scanner;

import components.Note;
import components.Fretboard.Fretboard;
import components.Fretboard.Fretboard1;

/**
 * Demonstrates how the Fretboard component can be used to store and access the
 * fretboard configuration of multiple string instruments. It also works as a
 * good tool to help memorize the fretboard.
 *
 * @author Noah Rhea
 */
public class FretboardUseOne {

    private FretboardUseOne() {

    }

    public static void main(String[] args) {
        Fretboard electricGuitar = new Fretboard1(
                new Note[] { Note.E, Note.A, Note.D, Note.G, Note.B, Note.E },
                22);
        Fretboard acousticGuitar = new Fretboard1(
                new Note[] { Note.E_FLAT, Note.A_FLAT, Note.D_FLAT, Note.G_FLAT,
                        Note.B_FLAT, Note.E_FLAT },
                20);
        Fretboard bassGuitar = new Fretboard1(
                new Note[] { Note.E, Note.A, Note.D, Note.G }, 24);

        //I need to know the open note of each low string:
        System.out.println(electricGuitar.noteAt(0, 0));
        System.out.println(acousticGuitar.noteAt(0, 0));
        System.out.println(bassGuitar.noteAt(0, 0));

        //Personal Fretboard memorizarion Test for my personal electric guitar:
        Scanner in = new Scanner(System.in);
        System.out.println("Electric Guitar Fretboard Quiz:");

        Random strR = new Random();
        Random fretR = new Random();
        for (int i = 0; i < 10; i++) {
            int str = strR.nextInt(electricGuitar.stringCount());
            int fret = fretR.nextInt(electricGuitar.fretCount() + 1);
            System.out.println("What is the note at String: " + str + ", Fret "
                    + fret + "?");
            String input = in.nextLine();
            if (input.equals(electricGuitar.noteAt(str, fret).toString())) {
                System.out.println("Great Job!");
            } else {
                System.out.println("WRONG! The correct answer is: "
                        + electricGuitar.noteAt(str, fret).toString());
            }
        }

        in.close();
    }

}
