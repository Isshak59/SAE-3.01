package test.java;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.After;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import main.java.person.Person;
import main.java.person.Stats;

public class testPerson {
    private Person p1;
    private Person p2;

    // @BeforeEach
    // public void setUp() {
    // p1 = new Person("Inoxtag", 100, 1, new Stats(10, 50, 0, 0, 0));
    // p2 = new Person("JaneOSKOUR", 25, 2, new Stats(20, 40, 0, 0, 0));
    // }

    @Test
    public void testDamageAndDeath() {
        p1 = new Person("Inoxtag", 100, 1, new Stats(10, 50, 0, 0, 0));
        p2 = new Person("JaneOSKOUR", 25, 2, new Stats(20, 40, 0, 0, 0));
        p1.attack(p2);
        assertTrue(p2.getHp() < 25);
        p1.attack(p2);
        p1.attack(p2);
        assertEquals(0.0, p2.getHp());
        assertFalse(p2.isAlive());
    }

    @Test
    public void testHealing() {
        p1 = new Person("Inoxtag", 100, 1, new Stats(10, 50, 0, 0, 0));
        p2 = new Person("JaneOSKOUR", 25, 2, new Stats(20, 40, 0, 0, 0));
        p1.attack(p2);
        p1.heal(1);
        assertTrue(p1.getHp() > 80);
    }

    @Test
    public void testXp() {
        p1 = new Person("Inoxtag", 100, 1, new Stats(10, 50, 0, 0, 0));
        p1.setExperience(1);
        assertTrue(p1.getExperience() == 0);
        assertTrue(p1.getNiveau() == 2);
        p1.setExperience(2);
        assertTrue(p1.getExperience() == 0);
        assertTrue(p1.getNiveau() == 3);
        p1.setExperience(3);
        assertTrue(p1.getExperience() == 0);
        assertTrue(p1.getNiveau() == 4);
    }
}
