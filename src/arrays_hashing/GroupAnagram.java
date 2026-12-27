/*
 * 49. Group Anagrams — https://leetcode.com/problems/group-anagrams/
 * Pattern:  hashing (canonical key: the sorted word)
 * Approach: sort each word's letters to get a label; map label → list of words;
 *           return the map's lists
 * Time: O(n · k log k)   Space: O(n · k)   (n words, max length k)
 * Brute force tried first: compare every pair with isAnagram + used[] → O(n² · k), TLE
 * Date: 2026-12-27   Assisted: yes (map value type, String from char[], missing add in else)
 */

package arrays_hashing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class GroupAnagram {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        HashMap<String, List<String>> map = new HashMap<>();
        for(int i = 0; i <strs.length; i++){
            // Convert String to char array and sort it.
            char [] temp = strs[i].toCharArray();
            Arrays.sort(temp);
            String str = new String(temp);
            List<String> strlist = new ArrayList<>();

            if(map.containsKey(str)){
                strlist = map.get(str);
                strlist.add(strs[i]);
                map.put(str, strlist);
            }else{
                strlist.add(strs[i]);
                map.put(str, strlist);
            }
        }

        for(String str1 : map.keySet()){
            result.add(map.get(str1));
        }

        return result;
    }
}
