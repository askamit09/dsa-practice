package arrays_hashing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TopKFrequentElementsTest {

    @Test
    void returnsTheKMostFrequentNumbers(){
        TopKFrequentElements solver = new TopKFrequentElements();
        int [] nums =  {1,2,2,3,3,3,3,3,3,3,3,3,3,7,7,8,7,7,7,7};
        int k = 2;

        assertArrayEquals(new int[]{3, 7}, solver.topKFrequent(nums, k));
//                ^ expected        ^ actual: what your method returns
    }

    @Test
    void returnsTheOnlyNumberWhenArrayHasOneElement(){
        TopKFrequentElements solver = new TopKFrequentElements();
        int [] nums =  {7};
        int k = 1;

        assertArrayEquals(new int[]{7}, solver.topKFrequent(nums, k));
//                ^ expected        ^ actual: what your method returns
    }






}