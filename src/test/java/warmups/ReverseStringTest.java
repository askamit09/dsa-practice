package warmups;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReverseStringTest {
    @Test
    void reversesTheCharacters(){
        char[] s = {'h','e','l','l','o'};
        char[] expected = {'o','l','l','e','h'};
        ReverseString solver = new ReverseString();

        solver.reverseString(s);
        assertArrayEquals(expected, s);
    }

    @Test
    void handlesASingleCharacter(){
        char[] s = {'a'};
        char[] expected = {'a'};
        ReverseString solver = new ReverseString();

        solver.reverseString(s);
        assertArrayEquals(expected, s);
    }
}