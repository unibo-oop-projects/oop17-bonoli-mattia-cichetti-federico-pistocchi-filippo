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

    private int modDelay;
    private int counter;
    private Map<ModEntity, Integer> activeMods;
    private World w;

    /**
     * Constructor that adds two listeners to GameLoop and CollisionManager components.
     * @param g the GameLoop
     */
    public ModManagerImpl(final GameLoop g, final int defaultModDelay) {
        this.activeMods = new HashMap<>();
        g.registerObserver(() -> this.tick());
        /* g.getCollisionManager().registerObserver(m -> addMod(m));*/
        this.modDelay = defaultModDelay;
        this.counter = 0;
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
        if (!this.activeMods.isEmpty()) {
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
        counter++;
        if (counter >= modDelay) {
            /*tryAddMod();*/
        }
    }

    /**/
    @Override
    public void setWorld(final World w) {
        this.w = w;
    }

    /**/
    @Override
    public void setModDelay(final int newModDelay) {
        this.modDelay = newModDelay;
    }

}
