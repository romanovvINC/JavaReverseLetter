package org.example.reverse;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class ReverseLetterTest {
    private final ReverseLetter reverse = new ReverseLetter();

    //defaultCases

    @Test
    public void reverseMultiRegisterLetters() {
        String result = reverse.reverseLetter("ABCDefGH");
        assertEquals("HGfeDCBA", result);
    }

    @Test
    public void reverse_IfContainsNonLetters() {
        String result = reverse.reverseLetter("J@va the be$t!123");
        assertEquals("t@eb eht av$J!123", result);
    }

    @Test
    public void reverse_IfContainsNonLetters2() {
        String result = reverse.reverseLetter("1abcdefgh@@@lol!!!!_sampletext");
        assertEquals("1txetelpm@@@asl!!!!_olhgfedcba", result);
    }

    @Test
    public void reverse_IfContainsNonLetters3() {
        String result = reverse.reverseLetter("4ndreyKul4g1nTheBe$t!");
        assertEquals("4teBehTng4l1uKyerd$n!", result);
    }

    @Test
    public void reverse_IfContainsSpecialSymbolAtBorders() {
        String result = reverse.reverseLetter("!abcdabcd_");
        assertEquals("!dcbadcba_", result);
    }

    @Test
    public void reverse_IfContainsSpecialSymbolAtCenter() {
        String result = reverse.reverseLetter("abcd!abcd");
        assertEquals("dcba!dcba", result);
    }

    @Test
    public void returnSameString_IfContainsNoLetters() {
        String result = reverse.reverseLetter("1!2!3_4_@");
        assertEquals("1!2!3_4_@", result);
    }

    @Test
    public void returnSameString_ifContainsOnlyOneLetter() {
        String result = reverse.reverseLetter("z");
        assertEquals("z", result);
    }

    //specialCases

    @Test
    public void returnEmptyString_IfContainsEmptyString() {
        String result = reverse.reverseLetter("");
        assertEquals("", result);
    }

    @Test
    public void returnNull_IfContainsNull() {
        String result = reverse.reverseLetter(null);
        assertNull(result);
    }
}
