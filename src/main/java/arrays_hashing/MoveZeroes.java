/*
 * 283. Move Zeroes — https://leetcode.com/problems/move-zeroes/
 * Pattern:  two pointers (read / write)
 * Approach: nz reads every number; z is the first free spot at the front.
 *           Swap each non-zero forward to z, then z++. Swapping a spot with itself is harmless.
 * Time: O(n)   Space: O(1)
 * Date: 2026-12-27   Assisted: yes (solution + walkthrough; rewritten myself)
 */

package arrays_hashing;

public class MoveZeroes {
    public void moveZeroes(int[] nums) {
        int nz = 0;
        int z = 0;


        while(nz < nums.length){
            if(nums[nz] != 0){
                int temp = nums[nz];
                nums[nz] = nums[z];
                nums[z] = temp;
                z++;
            }
            nz++;
        }
    }
}
