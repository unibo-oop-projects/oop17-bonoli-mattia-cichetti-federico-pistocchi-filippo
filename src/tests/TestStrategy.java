package tests;

import org.junit.Test;

import model.obstacle.CentersIterator;
import model.obstacle.CommonObstaclePostionStrategy;
import model.obstacle.ObstacleType;

public class TestStrategy {
    

    @Test
    public void test() {
        
        final CentersIterator s = new CommonObstaclePostionStrategy(ObstacleType.BIG_LOG);
        
        System.out.println(s.next());
        System.out.println(s.next());
        System.out.println(s.hasNext());
        System.out.println(s.next());




        
        
        
    }

}
