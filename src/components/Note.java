package components;

/**
 * The possible notes that could be found on the fretboard.
 */
public enum Note {
    /** Standard Notes in English music. */
    C, C_SHARP, D, D_SHARP, E, F, F_SHARP, G, G_SHARP, A, A_SHARP, B;

    /** Flat Notes of comparable sharp notes. */
    public static final Note D_FLAT = C_SHARP;
    /** E flat to D Sharp. */
    public static final Note E_FLAT = D_SHARP;
    /** G flat to F sharp. */
    public static final Note G_FLAT = F_SHARP;
    /** A flat to G sharp. */
    public static final Note A_FLAT = G_SHARP;
    /** B flat to A sharp. */
    public static final Note B_FLAT = A_SHARP;

    @Override
    public String toString() {
        return this.name();
    }
}
