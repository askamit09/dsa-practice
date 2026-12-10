
/*
 * 27. Remove Element — https://leetcode.com/problems/remove-element/
 * Pattern:  two pointers (read / write)
 * Approach: reader i scans every number; writer j copies each kept number forward; j = count kept
 * Time: O(n)   Space: O(1)
 * Date: 2026-12-10   Assisted: yes (shown the read/write pattern)
 */

package warmups;

public class RemoveElement {
    public int removeElement(int[] nums, int val) {
        int j = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != val){
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }
}
