package controller;


import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import model.mod.ModEntity;
import model.world.World;

/**
 * The default implementation for the ModManager.
 *
 */
public class ModManagerImpl implements ModManager {

    private Map<ModEntity, Integer> activeMods;
    private World w;

    /**
     * Constructor that adds two listeners to GameLoop and CollisionManager components.
     * @param g the GameLoop
     */
    public ModManagerImpl(final GameLoop g) {
        this.activeMods = new HashMap<>();
        /* g.addListener(() -> tick());
         * g.getCollisionManager().addListener(m -> addMod(m));
         */
    }

    /**/
    @Override
    public void addMod(final ModEntity m) {
        this.activeMods.put(m, m.getModType().getTimeActive());
        /*m.getModType().getMod().execute(game);*/
    }

    /**/
    @Override
    public void tick() {
        this.activeMods.entrySet().forEach(e -> e.setValue(e.getValue() - 1));
        final Map<ModEntity, Integer> toFix = this.activeMods.entrySet().stream()
                                                       .filter(e -> e.getValue() == 0)
                                                       .collect(Collectors.toMap(p -> p.getKey(), p -> p.getValue()));
        if (!toFix.isEmpty()) {
            /*toFix.entrySet().forEach(e -> { 
             *     e.getKey().getModType().getFixer().execute(game));
             *     activeMods.remove(e.getKey());
             * }*/
        }
    }

    /**/
    @Override
    public void setWorld(final World w) {
        this.w = w;
    }

}
