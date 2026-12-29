/*
 * 27. Remove Element — https://leetcode.com/problems/remove-element/
 * Pattern:  two pointers (read / write)
 * Approach: reader i visits every number; writer j copies each kept number to nums[j], then j++.
 *           Return j (= how many were kept).
 * Time: O(n)   Space: O(1)
 * First solved: 2026-12-10 (read the solution)
 * Redo: 2026-12-28, failed: moved j on every number and copied in the wrong branch; fixed after the writer-rule hint
 */

package warmups;

public class RemoveElement {
    public int removeElement(int[] nums, int val) {
        int i = 0;
        int j = 0;

        while(i<nums.length){
            if(nums[i] != val){
                int temp = nums[i];
                nums[j] = temp;
                j++;
            }
            i++;
        }
        return j;
    }
}
