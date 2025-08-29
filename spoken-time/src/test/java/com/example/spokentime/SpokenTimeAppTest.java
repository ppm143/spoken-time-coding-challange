package com.example.spokentime;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SpokenTimeAppTest {

    @Test
    void testNoon() {
        assertEquals("noon", SpokenTimeApp.convertToSpokenForm(12, 0));
    }

    @Test
    void testMidnight() {
        assertEquals("midnight", SpokenTimeApp.convertToSpokenForm(0, 0));
    }

    @Test
    void testQuarterPast() {
        assertEquals("quarter past four", SpokenTimeApp.convertToSpokenForm(4, 15));
    }

    @Test
    void testHalfPast() {
        assertEquals("half past seven", SpokenTimeApp.convertToSpokenForm(7, 30));
    }

    @Test
    void testQuarterTo() {
        assertEquals("quarter to twelve", SpokenTimeApp.convertToSpokenForm(23, 45));
    }

    @Test
    void testFivePast() {
        assertEquals("five past two", SpokenTimeApp.convertToSpokenForm(2, 5));
    }

    @Test
    void testTwentyTo() {
        assertEquals("twenty to nine", SpokenTimeApp.convertToSpokenForm(8, 40));
    }
}
