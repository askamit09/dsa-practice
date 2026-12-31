package arrays_hashing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TwoSumTest {

    @Test
    void findsThePairThatAddsUpToTarget(){
        int target = 9;
        int [] arr = {2,7,11,15};

        TwoSum solver = new TwoSum();
        assertArrayEquals(new int[] {1,0} , solver.twoSum(arr, target));
    }

    @Test
    void handlesNegativeNumbers(){
        int target = 0;
        int [] arr = {-3,4,3,90};

        TwoSum solver = new TwoSum();
        assertArrayEquals(new int[] {2,0}, solver.twoSum(arr, target));
    }
}