/*
 * 238. Product of Array Except Self — https://leetcode.com/problems/product-of-array-except-self/
 * Pattern:  prefix / suffix products
 * Approach: left[i] = product of everything before i; right[i] = product of everything after i;
 *           answer[i] = left[i] * right[i]. No division (the problem forbids it).
 * Time: O(n)   Space: O(n) extra (left + right arrays); O(1) extra possible by reusing the output array
 * Date: 2026-12-30   Assisted: yes (hint: split into left × right; index pointers for the right side)
 */

package arrays_hashing;

public class ProductOfArrayExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int [] numsLeft = new int[nums.length];
        int [] numsRight = new int[nums.length];
        int [] res = new int[nums.length];

        numsLeft[0] = 1;
        numsRight[nums.length-1] = 1;

        for(int i = 1; i < nums.length; i++){
            numsLeft[i] = numsLeft[i-1] * nums[i-1];

            numsRight[nums.length - 1 - i] =  numsRight[nums.length-i] * nums[nums.length-i];
        }

        // System.out.println(Arrays.toString(numsLeft));
        // System.out.println(Arrays.toString(numsRight));

        for(int i = 0; i < nums.length; i++){
            res[i] = numsLeft[i] * numsRight[i];
        }

        return res;
    }
}
