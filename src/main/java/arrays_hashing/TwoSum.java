/*
 * 1. Two Sum — https://leetcode.com/problems/two-sum/
 * Pattern:  hashing (look up the complement)
 * Approach: one pass; for each number check whether target − nums[i] is already in the map
 *           (number → index); if yes return both indexes, else put nums[i] → i
 * Time: O(n)   Space: O(n)
 * First solved: 2026-12-22 (brute force alone; HashMap version assisted)
 * Redo: 2026-12-30, failed: forgot why a map / key vs value; wrote the code alone once the idea was rebuilt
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
        int[] res = new int[2];
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i<nums.length; i++){
            if(map.containsKey(target-nums[i])){
                res[0] = i;
                res[1] = map.get(target-nums[i]);
                return res;
            }else{
                map.put(nums[i], i);
            }
        }
        return res;
    }
}

