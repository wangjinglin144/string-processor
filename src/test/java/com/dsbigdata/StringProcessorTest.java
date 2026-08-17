package com.dsbigdata;

import org.junit.Test;
import java.util.Map;
import static org.junit.Assert.*;

public class StringProcessorTest {

    private final StringProcessor processor = new StringProcessor();

    @Test
    public void testReverseString() {
        String result = processor.reverseString("hello");
        assertEquals("olleh", result);
        assertEquals("", processor.reverseString(""));
        assertEquals("a", processor.reverseString("a"));
    }

    @Test
    public void testCountCharacterFrequency() {
        Map<Character, Integer> map = processor.countCharacterFrequency("character");
        assertEquals(2, map.get('c').intValue());
        assertEquals(1, map.get('h').intValue());
        assertEquals(2, map.get('a').intValue());
        assertEquals(2, map.get('r').intValue());
        assertEquals(1, map.get('t').intValue());
        assertEquals(1, map.get('e').intValue());
    }
}