package controller;

import utilities.Constants;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

import model.GameLogic;
import model.gameobject.GameObjectImpl.GameObjectType;
import model.mod.ModAlreadyPresentException;
import model.mod.ModEntity;
import model.mod.ModObstacle;
import model.mod.ModType;

/**
 * The default implementation for the ModManager.
 *
 */
public class ModManagerImpl implements ModManager {

    private static final int MOD_LIMIT = 4;
    private static final double MOD_SPAWN_RATE = 1 / 3;

    private long modDelay;
    private long counter;
    private int modsOnStage;
    private Map<ModObstacle, Integer> activeMods;
    private GameLogic game;

    /**
     * Constructor that adds two listeners to GameLoop and CollisionManager components.
     * @param g the GameLoop
     * @param defaultModDelay The delay between the spawning of two mods. It changes with difficulty.
     */
    public ModManagerImpl(final GameLoop g, final long defaultModDelay) {
        this.activeMods = new HashMap<>();
        g.registerObserver(i -> this.tick());
        g.getGame().registerObserver(m ->  this.activateMod((ModObstacle) m));
        this.game = g.getGame();
        this.modDelay = defaultModDelay;
        this.counter = 0;
        this.modsOnStage = 0;
    }

    /**/
    @Override
    public void activateMod(final ModObstacle m) {
        this.activeMods.put(m, m.getModType().getTimeActive());
        m.getModType().getMod().execute(game);
        this.modsOnStage--;
        System.out.println("Activated Mod: " + m.getModType().name());
    }

    /**/
    @Override
    public void tick() {
        counter++;
        if (!this.activeMods.isEmpty()) {
            this.activeMods.entrySet().forEach(e -> e.setValue(e.getValue() - 1));
            final Map<ModObstacle, Integer> toFix = this.activeMods.entrySet().stream()
                                                           .filter(e -> e.getValue() == 0)
                                                           .collect(Collectors.toMap(p -> p.getKey(), 
                                                                                   p -> p.getValue()));
            if (!toFix.isEmpty()) {
                toFix.entrySet().forEach(e -> { 
                    e.getKey().getModType().getFixer().execute(game);
                    activeMods.remove(e.getKey());
                });
            }
        }
        if (counter >= modDelay && modsOnStage < MOD_LIMIT) {
            //System.out.println("Trying to add mod");
            tryAddingMod();
            counter = 0;
        }
    }

    private void tryAddingMod() {
        final Random rand = new Random();
        double spawnChance = rand.nextDouble();
        //System.out.println(spawnChance);
        if (spawnChance > MOD_SPAWN_RATE) {
            spawnChance = rand.nextDouble();
            //System.out.println(spawnChance);
            final int chosenTypeIndex = rand.nextInt(Constants.MODARRAY.length);
            final ModType chosenType = Constants.MODARRAY[chosenTypeIndex];
            //System.out.println(chosenType.toString());
            if (spawnChance >= (1 - chosenType.getChance())) {
                final int chosenLane = rand.nextInt(game.getWorld().getLane().size());
                final double center = rand.nextDouble() 
                        * (Constants.WORLD_RIGHT_LIMIT - (GameObjectType.MOD.getWidth() / 2));
                try {
                    game.getWorld().getLane().get(chosenLane).addMod(
                            new ModEntity(GameObjectType.MOD.create(center), chosenType));
                    System.out.println("Mod Added!" + " " + chosenLane + " " + chosenType + " " + center);
                    this.modsOnStage++;
                } catch (ModAlreadyPresentException e) {
                }
            }
        }
    }

    /**/
    @Override
    public void setGameLogic(final GameLogic g) {
        this.game = g;
        this.modsOnStage = 0;
    }

    /**/
    @Override
    public void setModDelay(final int newModDelay) {
        this.modDelay = newModDelay;
    }

}
