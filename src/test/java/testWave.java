package test.java;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import main.java.Wave;

public class testWave {

    @Test
    public void testWaveFunctionality() {
        Wave wave = new Wave(5);
        assertTrue(wave.getWave() > 0);
    }
}
