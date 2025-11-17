package edu.kennesaw.seclass;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class MyCustomStringTest {

    private MyCustomStringInterface mycustomstring;

    @Before
    public void setUp() {
        mycustomstring = new MyCustomString();
    }

    @After
    public void tearDown() {
        mycustomstring = null;
    }

    @Test
    public void testCountNumbers1() {
        mycustomstring.setString("H3y, l3t'5 put s0me d161ts in this 5tr1n6!11!!");
        assertEquals(9, mycustomstring.countNumbers());
    }

    @Test
    public void testCountNumbers2() {
        mycustomstring.setString("No digits in this sentence!");
        assertEquals(0, mycustomstring.countNumbers());
    }

    @Test
    public void testCountNumbers3() {
        mycustomstring.setString("a1b2c3d4");
        assertEquals(4, mycustomstring.countNumbers());
    }

    @Test
    public void testCountNumbers4() {
        mycustomstring.setString("##12ab###345!!67??89");
        assertEquals(4, mycustomstring.countNumbers());
    }

    @Test
    public void testCountNumbers5() {
        mycustomstring.setString("");
        assertEquals(0, mycustomstring.countNumbers());
    }

    @Test
    public void testCountNumbers6() {
        mycustomstring.setString(null);
        assertEquals(0, mycustomstring.countNumbers());
    }

    @Test
    public void testReverseNCharacters3() {
        mycustomstring.setString("abcdefg");
        assertEquals("cbafedg", mycustomstring.reverseNCharacters(3, false));
    }

    @Test
    public void testReverseNCharacters4() {
        mycustomstring.setString("abcdefg");
        assertEquals("dcbaXgfe", mycustomstring.reverseNCharacters(4, true));
    }

    @Test
    public void testReverseNCharacters5() {
        mycustomstring.setString("testing");
        assertEquals("gnitset", mycustomstring.reverseNCharacters(7, false));
    }

    @Test
    public void testReverseNCharacters6() {
        mycustomstring.setString("cat");
        assertEquals("tac", mycustomstring.reverseNCharacters(10, false));
    }

    @Test
    public void testReverseNCharacters7() {
        mycustomstring.setString("cat");
        assertEquals("XXXtac", mycustomstring.reverseNCharacters(6, true));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testReverseNCharacters8() {
        mycustomstring.setString("abc");
        mycustomstring.reverseNCharacters(0, false);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testReverseNCharacters9() {
        mycustomstring.setString("abc");
        mycustomstring.reverseNCharacters(-3, true);
    }

    @Test(expected = NullPointerException.class)
    public void testReverseNCharacters10() {
        mycustomstring.setString(null);
        mycustomstring.reverseNCharacters(3, false);
    }

    @Test
    public void testReverseNCharacters11() {
        mycustomstring.setString("Hi! There?");
        assertEquals("iH !hTre?e", mycustomstring.reverseNCharacters(2, false));
    }

    @Test
    public void testConvertDigitsToNamesInSubstring2() {
        mycustomstring.setString("Value: 416 is here.");
        mycustomstring.convertDigitsToNamesInSubstring(8, 10);
        assertEquals("Value: Fouronesix is here.", mycustomstring.getString());
    }

    @Test
    public void testConvertDigitsToNamesInSubstring3() {
        mycustomstring.setString("abcdefg");
        mycustomstring.convertDigitsToNamesInSubstring(2, 5);
        assertEquals("abcdefg", mycustomstring.getString());
    }

    @Test
    public void testConvertDigitsToNamesInSubstring4() {
        mycustomstring.setString("d161 is a sequence");
        mycustomstring.convertDigitsToNamesInSubstring(2, 4);
        assertEquals("dOnesixonet is a sequence", mycustomstring.getString());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConvertDigitsToNamesInSubstring5() {
        mycustomstring.setString("abc123");
        mycustomstring.convertDigitsToNamesInSubstring(5, 2);
    }

    @Test(expected = MyIndexOutOfBoundsException.class)
    public void testConvertDigitsToNamesInSubstring6() {
        mycustomstring.setString("12345");
        mycustomstring.convertDigitsToNamesInSubstring(0, 3);
    }

    @Test(expected = MyIndexOutOfBoundsException.class)
    public void testConvertDigitsToNamesInSubstring7() {
        mycustomstring.setString("12345");
        mycustomstring.convertDigitsToNamesInSubstring(2, 10);
    }

    @Test(expected = NullPointerException.class)
    public void testConvertDigitsToNamesInSubstring8() {
        mycustomstring.setString(null);
        mycustomstring.convertDigitsToNamesInSubstring(1, 2);
    }

    @Test
    public void testConvertDigitsToNamesInSubstring9() {
        mycustomstring.setString("a12b34c56d");
        mycustomstring.convertDigitsToNamesInSubstring(3, 8);
        assertEquals("aOne2bThreefourcFived", mycustomstring.getString());
    }

    @Test
    public void testConvertDigitsToNamesInSubstring10() {
        mycustomstring.setString("##99--88@@");
        mycustomstring.convertDigitsToNamesInSubstring(3, 8);
        assertEquals("##Ninenine--EightEight@@", mycustomstring.getString());
    }

    @Test
    public void testConvertDigitsToNamesInSubstring11() {
        mycustomstring.setString("start 777 end");
        mycustomstring.convertDigitsToNamesInSubstring(7, 9);
        assertEquals("start Sevensevenseven end", mycustomstring.getString());
    }
}
