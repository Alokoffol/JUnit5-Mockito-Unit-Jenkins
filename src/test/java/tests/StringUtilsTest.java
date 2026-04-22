package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import util.StringUtils;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    @Test
    void testIsBlank() {
        Assertions.assertTrue(StringUtils.isBlank(null));
        assertTrue(StringUtils.isBlank(""));
        assertTrue(StringUtils.isBlank("   "));
        assertFalse(StringUtils.isBlank("hello"));
    }

    @Test
    void testReverse() {
        assertNull(StringUtils.reverse(null));
        assertEquals("olleh", StringUtils.reverse("hello"));
        assertEquals("", StringUtils.reverse(""));
    }

    @Test
    void testCountVowels() {
        assertEquals(2, StringUtils.countVowels("hello"));
        assertEquals(0, StringUtils.countVowels("bcdfg"));
        assertEquals(5, StringUtils.countVowels("AEIOU"));
        assertEquals(0, StringUtils.countVowels(null));
    }
}