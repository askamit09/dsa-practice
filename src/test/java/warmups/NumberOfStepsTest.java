package warmups;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumberOfStepsTest {
    @Test
    void countsStepsToReachZero(){
        int num = 14;
        NumberOfSteps solver = new NumberOfSteps();

        assertEquals(6, solver.numberOfSteps(num));
    }

    @Test
    void returnsZeroForZero(){
        int num = 0;
        NumberOfSteps solver = new NumberOfSteps();

        assertEquals(0, solver.numberOfSteps(num));
    }
}