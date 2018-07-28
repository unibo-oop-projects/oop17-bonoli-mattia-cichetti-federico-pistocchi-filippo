package model.mod;

/**
 * Enumeration of Mod types. Differences between Mod types will determine 
 * the code executed by the ModEngine when a Mod is activated.
 * Adding mods in here is fairly easy. This enumeration should be intended
 * as a declaration of all possible mods in the game. ModEngine's code should be seen
 * as their direct implementations.
 */
public enum ModType {

   /**
    * FASTERSPEED is a malus that modifies lane objects' speed.
    */
   FASTERSPEED,
   /**
    * INVERTEDCONTROLS is a malus that modifies howmalus the frog reacts to player's commands.
    * UP will move the frog DOWN
    * DOWN will move the frog UP
    * LEFT will move the frog RIGHT
    * RIGHT will move the frog LEFT
    */
   INVERTEDCONTROLS,
   /**
    * LESSTIME malus simply subtracts some time from the timer.
    */
   LESSTIME,
   /**
    * RESTART puts the frog back at the starting point on the first SafeLane.
    */
   RESTART,
   /**
    * DOUBLEJUMP malus (for certain people who are trying to beat the game faster might be a 
    * bonus) doubles each of the frog's movement by two.
    */
   DOUBLEJUMP,
   /**
    * ADDSCORE is the most basic bonus of them all. It just adds some score.
    */
   ADDSCORE,
   /**
    * ADDLIFE adds a life to the frog.
    */
   ADDLIFE,
   /**
    * SUBTRACTLIFE subtracts a life to the frog. If the life subtracted is the last one,
    * the game ends.
    */
   SUBTRACTLIFE;

    /* All Mods visually look the same, so the LENGTH constant defines the square length */
    private static final double LENGTH = 1;
    /* Also, all Mods look the same (but this is easily changeable creating a constructor
     * similar to ObstacleBaseType's enum                                               */
    private static final String TEXTURE = "res/img/mod.png";

    /**
     * This method returns the length of the Mod object. A Mod object is a square sized length*length
     * @return length of the Mod object
     */
    public double getLength() {
        return LENGTH;
    }

    /**
     * This method returns the String indicating the location of the texture for the mod type.
     * In the original game all mods look the same, but with changes in the future
     * any mod might have a different texture.
     * @return texture The location of the mod.
     */
    public String getTextureLocation() {
        return TEXTURE;
    }
}
