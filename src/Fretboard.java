
import components.list.List;

/**
 *
 * Fretboard
 */
public interface Fretboard extends FretboardKernel {

    /**
     * Finds and returns every position on {@code int} string in {@code this}
     * containing {@code Note} n.
     * 
     * @param n
     *            the {@code Note} to find.
     * @param string
     *            the {@code int} string to search.
     * @return a {@code List} of positions.
     * @requires n != null, string != null, 0 <= string < this.stringCount()
     * @ensures
     */
    List<Position> findPositions(Note n, int string);

    /**
     * Finds and returns every position in {@code this} containing {@code note}
     * n.
     * 
     * @param n
     *            the {@code Note} to find.
     * @return the {@code List} of positions.
     * @requires n != null, this.fretCount > 0, this.stringCount > 0;
     * @ensures
     */
    List<Position> findPositions(Note n);

    /**
     * Finds the {@code Note} located at the given {@code int} string and
     * {@code int} fret in {@code this}.
     * 
     * @param string
     *            the {@code int} of the string position in {@code this}
     * @param fret
     *            the {@code int} of the fret position in {@code this}
     * @return the {@code Note} at the string and fret position in {@code this}
     * @requires 0 <= string < this.stringCount(), 0 <= fret < this.fretCount()
     * @ensures
     */
    Note noteAt(int string, int fret);

    /**
     * Find the {@code Note} located at the given {@code Position} pos in
     * {@code this}.
     * 
     * @param pos
     *            the {@code position} on the fretboard.
     * @return the {@code Note} of {@code Position} pos.
     * @requires pos != null
     * @ensures
     */
    Note noteAt(Position pos);

}
