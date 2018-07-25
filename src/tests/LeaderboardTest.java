package tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;
import controller.LeaderboardManagerImpl;
import utilities.Pair;
import controller.LeaderboardManager;

/**
 * JUnit test for leaderboard manager.
 */
public class LeaderboardTest {

    /**
     * test for addScore method.
     */
    @Test
    public void testAddScore() {
        final LeaderboardManager lm = new LeaderboardManagerImpl();
        assertTrue(lm.getScoreList().isEmpty());
        //add a score
        Pair<String, Integer> newScore = new Pair<>("Test", 100);
        lm.addScore(newScore);
        assertFalse(lm.getScoreList().isEmpty());
        assertEquals(lm.getScoreList().get(0).getX(), newScore.getX());
        assertEquals(lm.getScoreList().get(0).getY(), newScore.getY());
    }
    /**
     * test for resetScore.
     */
    @Test
    public void testResetScore() {
        final LeaderboardManager lm = new LeaderboardManagerImpl();
        lm.addScore(new Pair<String, Integer>("Test", 100));
        assertFalse(lm.getScoreList().isEmpty());
        lm.resetAllScore();
        assertTrue(lm.getScoreList().isEmpty());
    }
}
