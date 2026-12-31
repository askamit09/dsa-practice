package warmups;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class RemoveDuplicatesTest {

    @Test
    void removesDuplicatesFromSortedArray() {
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        RemoveDuplicates solver = new RemoveDuplicates();

        int k = solver.removeDuplicates(nums);

        assertEquals(5, k);
        assertArrayEquals(new int[]{0, 1, 2, 3, 4}, Arrays.copyOf(nums, k));
    }

    @Test
    void keepsArrayWithNoDuplicates() {
        int[] nums = {1, 2, 3};
        RemoveDuplicates solver = new RemoveDuplicates();

        int k = solver.removeDuplicates(nums);

        assertEquals(3, k);
        assertArrayEquals(new int[]{1, 2, 3}, Arrays.copyOf(nums, k));
    }
}