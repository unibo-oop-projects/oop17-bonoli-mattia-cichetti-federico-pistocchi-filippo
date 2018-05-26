package model.mod;

/**
 * This exception is thrown by ModManager's spawnMod() method when a collected Mod
 * is not listed in the ModTypeImpl enumeration and therefore has no effect yet. 
 * It's thrown by default case.
 */
public class UnsupportedModException extends Exception {

    /**
     * idk me lo fa mettere poi magari lo tolgo.
     */
    private static final long serialVersionUID = 1L;

}
