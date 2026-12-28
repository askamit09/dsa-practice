/*
 * 1. Two Sum — https://leetcode.com/problems/two-sum/
 * Pattern:  hashing (complement lookup)
 *
 * twoSumBruteForce: check every pair
 *   Time: O(n²)   Space: O(1)                    Assisted: no
 *
 * twoSum: one pass; for each x, check if (target - x) was seen, then store x → index
 *   Time: O(n)   Space: O(n)                   Assisted: yes (key direction, check-then-put)
 *
 * Date: 2026-12-22
 */
package arrays_hashing;

import java.util.HashMap;

public class TwoSum {

    public int[] twoSumBruteForce(int[] nums, int target) {
        int[] out = {0, 1};
        for(int i = 0; i < nums.length-1; i++){
            int j = i + 1;
            while(j < nums.length){
                if(nums[i] + nums[j] == target){
                    out[0] = i;
                    out[1] = j;
                }
                j++;
            }
        }
        return out;
    }

    public int[] twoSum(int[] nums, int target) {
        int[] out = {0, 1};
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(target - nums[i])) {
                out[0] = map.get(target - nums[i]);
                out[1] = i;
            } else {
                map.put(nums[i], i);
            }
        }
        return out;
    }
}

