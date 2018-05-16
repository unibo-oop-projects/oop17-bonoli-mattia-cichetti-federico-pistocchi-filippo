package model.mod;

/**
 * Enumeration of Mod types. Differences between Mod types will determine 
 * the code executed by the ModEngine when a Mod is activated.
 */
public enum ModTypeImpl implements ModType {

    ;

    private static final int LENGTH = 1;

    @Override
    public int getLength() {
        return LENGTH;
    }
}
