package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import org.junit.Test;

import model.lane.Lane;
import model.mod.ModAlreadyPresentException;
import model.mod.ModEntity;
import model.mod.ModType;
import model.obstacle.GameObjectImpl.GameObjectType;
import model.world.World;
import model.world.WorldImpl;

public class TestMods {

    @Test
    public void testAddMod() {
        final World world = new WorldImpl.Builder().addSafeLane()
                .addStreet(2, GameObjectType.PURPLE_CAR, 4)
                .addStreet(4, GameObjectType.RACE_CAR, 2)
                .addStreet(2, GameObjectType.WHITE_CAR, 3)
                .addStreet(2, GameObjectType.TRUCK, 3)
                .addStreet(2, GameObjectType.TRUCK, 3)
                .addSafeLane()
                .addRiver(3, GameObjectType.SMALL_LOG, 4)
                .addRiver(2, GameObjectType.MEDIUM_LOG, 2)
                .addRiver(4, GameObjectType.SMALL_LOG, 4)
                .addRiver(3, GameObjectType.BIG_LOG, 1)
                .addRiver(4, GameObjectType.SMALL_LOG, 4)
                .build();
        for (int i = 0; i < world.getLane().size(); i++) {
            try {
                world.getLane().get(i).addMod(new ModEntity(10, ModType.ADDSCORE));
            } catch (ModAlreadyPresentException e) {
                System.err.println("Mod already present in this lane");
            }
        }
        for (int i = 0; i < world.getLane().size(); i++) {
            final Lane l = world.getLane().get(i);
            assertFalse(l.getMods().isEmpty());
            assertEquals(l.getMods().get(0), new ModEntity(10, ModType.ADDSCORE));
            assertFalse(l.getMods().get(0).equals(new ModEntity(12, ModType.ADDSCORE)));
        }
    }
}
