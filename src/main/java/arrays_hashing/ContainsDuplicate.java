/*
 * 217. Contains Duplicate — https://leetcode.com/problems/contains-duplicate/
 * Pattern:  hashing (HashSet)
 * Approach: add every number to a set; if the set is smaller than the array, something repeated
 * Time: O(n)   Space: O(n)
 * Date: 2026-12-22   Assisted: no (2 bug pointers from Claude)
 */

package arrays_hashing;

import java.util.HashSet;

public class ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<Integer>();
        for(int i = 0; i<nums.length; i++){
            set.add(nums[i]);
        }
        if(set.size() == nums.length){
            return false;
        }
        return true;
    }
}
