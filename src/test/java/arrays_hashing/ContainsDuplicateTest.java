package arrays_hashing;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContainsDuplicateTest {

    @Test
    void returnsTrueWhenThereIsADuplicate() {
        ContainsDuplicate solver = new ContainsDuplicate();
        assertTrue(solver.containsDuplicate(new int[]{1, 2, 3, 1}));
    }

    @Test
    void returnsFalseWhenThereIsNoDuplicate() {
        ContainsDuplicate solver = new ContainsDuplicate();
        assertFalse(solver.containsDuplicate(new int[]{1, 2, 3, 4}));
    }
}