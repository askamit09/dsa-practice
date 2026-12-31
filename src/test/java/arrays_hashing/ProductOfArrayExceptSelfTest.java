package arrays_hashing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductOfArrayExceptSelfTest {

    @Test
    void returnsProductOfAllOtherNumbers(){
        ProductOfArrayExceptSelf solver = new ProductOfArrayExceptSelf();
        int [] nums = {1,2,3,4};

        assertArrayEquals(new int[]{24,12,8,6} , solver.productExceptSelf(nums));
    }

    @Test
    void handlesAZeroInTheArray(){
        ProductOfArrayExceptSelf solver = new ProductOfArrayExceptSelf();
        int [] nums = {-1,1,0,-3,3};

        assertArrayEquals(new int[]{0,0,9,0,0}, solver.productExceptSelf(nums));
    }

}