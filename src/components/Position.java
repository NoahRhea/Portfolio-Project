package components;

/**
 * Records a position on the fretboard of the string and fret.
 *
 * @param string
 *            the string position
 * @param fret
 *            the fret position
 */
public record Position(int string, int fret) {

    @Override
    public String toString() {
        return "String: " + this.string + " Fret: " + this.fret;
    }

}
