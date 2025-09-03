package test.java;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import main.java.person.Boss;
import main.java.person.Stats;

public class testBoss {
    @Test
    public void testBossLvlUp() {
        Boss player = new Boss("BossTest", 100, 1, new Stats(10, 50, 0, 0, 0));
        player.setExperience(1);
        assertEquals(2, player.getNiveau());
        assertTrue(0.0 == player.getExperience());
        player.setExperience(1);
        assertEquals(2, player.getNiveau());
        
        assertTrue(1.0 == player.getExperience());
    }
}
