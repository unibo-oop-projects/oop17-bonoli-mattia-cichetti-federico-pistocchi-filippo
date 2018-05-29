package tests;

import javax.swing.JButton;
import javax.swing.JFrame;


import model.obstacle.ObstacleType;
import model.world.World;
import model.world.WorldImpl;

/**
 * Unit tests for Turtles.
 */
public class TestTurtle {

    public static void main(String[] args) {
        final World world = new WorldImpl.Builder()
                .addSafeLane()
                .addStreet(3, ObstacleType.RACE_CAR, 2)
                .addStreet(3, ObstacleType.RACE_CAR, 2)
                .addStreet(3, ObstacleType.RACE_CAR, 2)
                .addStreet(3, ObstacleType.RACE_CAR, 2)
                .addStreet(3, ObstacleType.RACE_CAR, 2)
                .addSafeLane()
                .addRiver(3, ObstacleType.TURTLE_SET_OF_2, 4)
                .addRiver(3, ObstacleType.TURTLE_SET_OF_3, 2)
                .addRiver(3, ObstacleType.BIG_LOG, 1)
                .addRiver(3, ObstacleType.BIG_LOG, 1)
                .addRiver(3, ObstacleType.BIG_LOG, 1)
                .build();


                final JFrame jf = new JFrame();
                final JButton button = new JButton("TARTE");
                button.addActionListener(a -> {
//                    world.getLane().get(7).getObstacle().get().forEach(o -> System.out.println(world.geTurtleManager().getTurtleState(o)));
                });
                jf.add(button);
                jf.pack();
                jf.setVisible(true);



    }
}
