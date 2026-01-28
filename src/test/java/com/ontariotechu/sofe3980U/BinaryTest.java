package com.ontariotechu.sofe3980U;

import org.junit.Test;
import static org.junit.Assert.*;

public class BinaryTest {

    @Test
    public void constructorEmptyString() {
        Binary b = new Binary("");
        assertEquals("0", b.getValue());
    }

    @Test
    public void constructorWithInvalidDigits() {
        Binary b = new Binary("10201");
        assertEquals("0", b.getValue());
    }

    @Test
    public void constructorWithInvalidChars() {
        Binary b = new Binary("abc");
        assertEquals("0", b.getValue());
    }

    @Test
    public void normalConstructor() {
        Binary b = new Binary("1010");
        assertEquals("1010", b.getValue());
    }

    @Test
    public void add() {
        Binary b1 = new Binary("1010");
        Binary b2 = new Binary("0011");
        assertEquals("1101", Binary.add(b1, b2).getValue());
    }

    @Test
    public void add2() {
        Binary b1 = new Binary("0");
        Binary b2 = new Binary("0");
        assertEquals("0", Binary.add(b1, b2).getValue());
    }

    @Test
    public void add3() {
        Binary b1 = new Binary("111");
        Binary b2 = new Binary("1");
        assertEquals("1000", Binary.add(b1, b2).getValue());
    }

    @Test
    public void add4() {
        Binary b1 = new Binary("101");
        Binary b2 = new Binary("101");
        assertEquals("1010", Binary.add(b1, b2).getValue());
    }

    @Test
    public void add5() {
        Binary b1 = new Binary("1100");
        Binary b2 = new Binary("101");
        assertEquals("10001", Binary.add(b1, b2).getValue());
    }

    // New tests for Design functions
    @Test
    public void testOr() {
        Binary b1 = new Binary("1010");
        Binary b2 = new Binary("0110");
        assertEquals("1110", Binary.or(b1, b2).getValue());
    }

    @Test
    public void testAnd() {
        Binary b1 = new Binary("1010");
        Binary b2 = new Binary("0110");
        assertEquals("0010", Binary.and(b1, b2).getValue());
    }

    @Test
    public void testMultiply() {
        Binary b1 = new Binary("101");
        Binary b2 = new Binary("11");
        assertEquals("1111", Binary.multiply(b1, b2).getValue()); // 5 * 3 = 15 => 1111
    }
}
