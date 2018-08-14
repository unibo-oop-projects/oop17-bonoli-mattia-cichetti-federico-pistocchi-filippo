package controller;
/**
 * game difficult.
 */
public enum GameDifficult {
    /**
     * easy mode.
     */
    EASY(0.5),
    /**
     * normal mode.
     */
    NORMAL(1),
    /**
     * hard mode.
     */
    HARD(1.5);

    private double multiplier;

    GameDifficult(final double m) {
        multiplier = m;
    }
    /**
     * get the multiplier.
     * @return multiplier
     */
    public double getMultiplier() {
        return multiplier;
    }

}
