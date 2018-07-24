package view;

/**
 * Enumeration that contains usable names for the objects in the view and their corresponding
 * Image files paths so that it is easy to modify paths or add more textures to the game.
 */
public enum TranslationToFile {
    /**
     * Request for the frog image.
     */
    FROG("res/img/frog/frog_normal_state.png"),
    /**
     * Request for the den image.
     */
    DEN("res/img/textures/den.png"),
    /**
     * Request for the last lane image.
     */
    LANE_END("res/img/textures/endlane.png"),
    /**
     * Request for the starting safe lane image.
     */
    LANE_FIRST("res/img/textures/firstlane.png"),
    /**
     * Request for the middle safe image.
     */
    LANE_MID("res/img/textures/safemidlane.png"),
    /**
     * Request for the street image.
     */
    STREET("res/img/textures/streetlane.png"),
    /**
     * Request for the water image.
     */
    WATER("res/img/textures/waterlane.png"),
    /**
     * Request for the mod image.
     */
    MOD("res/img/mod.png"),
    /**
     * Request for long car image.
     */
    CAR_LONG("res/img/obstacles/car/car_l.png"),
    /**
     * Request for medium car image.
     */
    CAR_MED("res/img/obstacles/car/car_m.png"),
    /**
     * Request for medium car image (second variant).
     */
    CAR_MED_WHITE("res/img/obstacles/car/car_m2.png"),
    /**
     * Request for short car image.
     */
    CAR_SHORT("res/img/obstacles/car/car_s.png"),
    /**
     * Request for long log image.
     */
    LOG_LONG("res/img/obstacles/log/log_l.png"),
    /**
     * Request for medium log image.
     */
    LOG_MED("res/img/obstacles/log/log_m.png"),
    /**
     * Request for short log image.
     */
    LOG_SHORT("res/img/obstacles/log/log_s.png");

    private final String path;

    TranslationToFile(final String str) {
        this.path = str;
    }

    /**
     * Method that gets the actual URL of the file location.
     * @return the requested file URL.
     */
    public String getUrl() {
        return this.path;
    }

}
