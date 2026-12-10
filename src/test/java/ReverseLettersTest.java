import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ReverseLettersTest {

    @Test
    public void reversesOnlyLetters() {
        String input = "J@va the be$t!123";
        String expected = "t@eb eht av$J!123";
        String actual = ReverseLetters.reverseLetter(input);

        assertEquals(expected, actual);
    }

    @Test
    public void returnsEmptyForEmptyString() {
        String input = "";
        String expected = "";
        String actual = ReverseLetters.reverseLetter(input);

        assertEquals(expected, actual);
    }

    @Test
    public void keepsSingleLetter() {
        String input = "a";
        String expected = "a";
        String actual = ReverseLetters.reverseLetter(input);

        assertEquals(expected, actual);
    }

    @Test
    public void returnReverseStringWithOnlyLetters() {
        String input = "java";
        String expected = "avaj";
        String actual = ReverseLetters.reverseLetter(input);

        assertEquals(expected, actual);
    }

    @Test
    public void returnSameStringWithoutLetters() {
        String input = "123 !@#";
        String expected = "123 !@#";
        String actual = ReverseLetters.reverseLetter(input);

        assertEquals(expected, actual);
    }

    @Test
    public void keepsSymbolsInPlace() {
        String input = "!ab@c#";
        String expected = "!cb@a#";
        String actual = ReverseLetters.reverseLetter(input);

        assertEquals(expected, actual);
    }

    @Test
    public void returnReverseStringWithOnlyLettersKeepsCase() {
        String input = "Java";
        String expected = "avaJ";
        String actual = ReverseLetters.reverseLetter(input);

        assertEquals(expected, actual);
    }

    @Test
    public void returnsEmptyStringForNullInput() {
        String actual = ReverseLetters.reverseLetter(null);
        assertEquals("", actual);
    }
}
