package org.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {
    StringUtils utils;

    @BeforeEach
    void setUp() { utils = new StringUtils(); }

    @ParameterizedTest
    @CsvSource({"madam,true", "racecar,true", "hello,false", "a,true", "'',true"})
    void testIsPalindrome(String input, boolean expected) {
        assertEquals(expected, utils.isPalindrome(input));
    }

    @Test
    void testReverse() {
        assertEquals("olleh", utils.reverse("hello"));
        assertNull(utils.reverse(null));
    }

    @Test
    void testIsBlank() {
        assertTrue(utils.isBlank(null));
        assertTrue(utils.isBlank(""));
        assertTrue(utils.isBlank("   "));
        assertFalse(utils.isBlank("abc"));
    }

    @AfterEach
    void tearDown() { utils = null; }

    @BeforeAll
    static void beforeAll() { System.out.println("Starting StringUtils tests"); }

    @AfterAll
    static void afterAll() { System.out.println("Finished StringUtils tests"); }
}

