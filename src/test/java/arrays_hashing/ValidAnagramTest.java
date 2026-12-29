package arrays_hashing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidAnagramTest {

    @Test
    void returnsTrueWhenValidAnagram(){
        ValidAnagram solver = new ValidAnagram();
        assertTrue(solver.isAnagram("amit", "tima"));
    }

    @Test
    void returnsFalseWhenNotAnagram(){
        ValidAnagram solver = new ValidAnagram();
        assertFalse(solver.isAnagram("amit", "time"));
    }

    @Test
    void returnsFalseWhenSameLettersButDifferentCounts(){
        ValidAnagram solver = new ValidAnagram();
        assertFalse(solver.isAnagram("acaaa", "aaacc"));
    }
}