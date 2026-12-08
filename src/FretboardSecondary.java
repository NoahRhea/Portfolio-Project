
public abstract class FretboardSecondary implements Fretboard {

    /**
     * Constants----------------------------------------------------------------
     */
    private static final int OCTAVE = 12;

    /*
     * Public Members-----------------------------------------------------------
     */

    /*
     * Common Methods (From Object)---------------------------------------------
     */

    @Override
    public string toString() {

    }

    @Override
    public boolean equals(Fretboard f) {

    }

    @Override
    public int hashCode() {

    }

    /*
     * Other Non-Kernel Methods-------------------------------------------------
     */

    @Override 
    public List<Position> findPositions(Note n, int string){
        assert (string <= this.stringCount())
                && (string >= 0) : "Violation of: String does not exist.";
        List<Position> result = new ArrayList<>();
        //get string tuning
        Note tuning = this.tuningOf(string);
        //find notes
        for (int i = 0; i <= this.fretCount(); i++) { //for each fret
            //ordinal of current note
            int currNote = (i + tuning.ordinal()) % 12;
            //if notes match, record position and add to list.
            if (n == Note.ordinal(currNote)) {
                Position p = new Position(string, i);
                result.add(p);
            }

        }
        return result;
    }

    @Override
    public List<Position> findPositions(Note n) {
        List<Position> result = new ArrayList<>();
        //get string tuning

        //find notes
        for (int j = 0; j < this.stringCount(); j++) { //for each string.
            Note tuning = this.tuningOf(j); //get tuning of string.
            for (int i = 0; i <= this.fretCount(); i++) { //for each fret.
                //ordinal of current note
                int currNote = (i + tuning.ordinal()) % 12;
                //if notes match, record position and add to list.
                if (n == Note.ordinal(currNote)) {
                    Position p = new Position(j, i);
                    result.add(p);
                }
            }
        }
        return result;
    }

    @Override
    public Note noteAt(int string, int fret) {
        assert (fret <= this.fretCount())
                && (fret >= 0) : "Violation of: Fret does not exist.";
        assert (string <= this.stringCount())
                && (string >= 0) : "Violation of: String does not exist.";
        Note n = this.tuningOf(string); //returns string tuning
        int pos = n.ordinal(); //position in Note enum of base note
        pos += fret; // pos is original position of note + fret number
        pos = pos % OCTAVE; //pos is enum ordinal value of Note
        n = Note.values()[pos]; //sets n to the correct note
        return n;rridenoeAt(Positio ps)

    assert (pos.fret <= this.fretCount())
            && (pos.fret >= 0) : "Violation of: Fret does not exist
    assert po.string <= this.stringCount())
           & (pos.srng >= 0) : "Violation of: String does not exist
    Nt n = this.tuningOf(pos.string); //returns string tun
    int posNote = this.n.ordinal(); //position in Note enum of base note
        posNote += pos.fret; // posNote is original position of note + fret number
        posNote = posNote % OCTAVE; //posNote is enum ordinal value of Note
        n = Note.values()[posNote]; //sets n to the correct note
        return n;
}
