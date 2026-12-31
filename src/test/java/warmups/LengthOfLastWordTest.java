package warmups;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LengthOfLastWordTest {

    @Test
    void returnsLengthOfLastWord(){
        String str = "Welcome to HomePage";
        LengthOfLastWord solver = new LengthOfLastWord();

        assertEquals(8, solver.lengthOfLastWord(str));
    }

    @Test
    void ignoresTrailingSpaces(){
        String str = "   fly me   to   the moon  ";
        LengthOfLastWord solver = new LengthOfLastWord();

        assertEquals(4, solver.lengthOfLastWord(str));
    }
}