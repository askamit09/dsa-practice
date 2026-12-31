package warmups;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RunningSumTest {

    @Test
    void returnsRunningSums(){
        int [] nums = {1,2,3,4};
        RunningSum solver = new RunningSum();

        assertArrayEquals(new int[] {1,3,6,10}, solver.runningSum(nums));
    }

    @Test
    void handlesASingleNumber(){
        int [] nums = {5};
        RunningSum solver = new RunningSum();

        assertArrayEquals(new int[] {5}, solver.runningSum(nums));
    }
}