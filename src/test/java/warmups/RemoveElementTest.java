package warmups;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class RemoveElementTest {

    @Test
    void removesAllCopiesOfVal() {
        RemoveElement solver = new RemoveElement();
        int[] nums = {3, 2, 2, 3};                       // 1. the input, in a variable so we can check it later
        int k = solver.removeElement(nums, 3);           // 2. call the method and keep what it returns

        assertEquals(2, k);                              // 3. check the count
        assertArrayEquals(new int[]{2, 2}, Arrays.copyOf(nums, k));   // 4. check the first k numbers
    }

    @Test
    void returnsZeroWhenEveryNumberIsVal(){
        RemoveElement solver = new RemoveElement();
        int[] nums = {4,4,4};
        int k = solver.removeElement(nums, 4);

        assertEquals(0, k);
        assertArrayEquals(new int[]{}, Arrays.copyOf(nums, k));
    }

}