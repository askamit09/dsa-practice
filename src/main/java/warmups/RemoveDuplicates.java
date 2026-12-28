
/*
 * 26. Remove Duplicates from Sorted Array — https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 * Pattern:  two pointers (read / write)
 * Approach: i = last kept index, j reads; when nums[j] differs from nums[i], keep it at i+1; return i+1
 * Time: O(n)   Space: O(1)
 * Date: 2026-12-10   Assisted: <yes if you opened Hint 2 or 3, otherwise no>
 */

package warmups;

public class RemoveDuplicates {
    public int removeDuplicates(int[] nums) {
        int i = 0;
        int j = 1;

        while(j<nums.length){
            if(nums[i] == nums [j]){
                j++;
            }else{
                i++;
                nums[i] = nums[j];
                j++;
            }
        }
        return i+1;
    }
}
