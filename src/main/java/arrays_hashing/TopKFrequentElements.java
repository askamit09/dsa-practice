/*
 * 347. Top K Frequent Elements — https://leetcode.com/problems/top-k-frequent-elements/
 * Pattern:  hashing (count) + sort pairs by count
 * Approach: count each number in a HashMap; copy map.entrySet() into a list;
 *           sort by count, biggest first: (a, b) -> b.getValue() - a.getValue(); take the first k keys
 * Time: O(n log n)   Space: O(n)
 * Faster later: heap of size k O(n log k), bucket sort O(n)
 * Date: 2026-12-31   Assisted: yes (entrySet → list, comparator lambda, list.get(i))
 */

package arrays_hashing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequentElements {
        public int[] topKFrequent(int[] nums, int k) {
            HashMap<Integer, Integer> map = new HashMap<>();
            int[] arr = new int[k];

            for (int i = 0; i < nums.length; i++) {
                if (map.containsKey(nums[i])) {
                    map.put(nums[i], (map.get(nums[i]) + 1));
                } else {
                    map.put(nums[i], 1);
                }
            }
            List<Map.Entry<Integer, Integer>> pairs = new ArrayList<>(map.entrySet());
            System.out.println("before sort: " + pairs);
            pairs.sort((a, b) -> {
                System.out.println("comparing " + a + " and " + b + " → " + (b.getValue() - a.getValue()));
                return b.getValue() - a.getValue();
            });

            for (int i = 0; i < k; i++) {
                arr[i] = pairs.get(i).getKey();
            }
            return arr;
        }
}
