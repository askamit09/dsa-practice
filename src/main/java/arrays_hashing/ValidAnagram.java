/*
 * 242. Valid Anagram — https://leetcode.com/problems/valid-anagram/
 * Pattern:  hashing (counting)
 * Approach: count each letter of s and t in two HashMaps, then compare the maps
 * Time: O(n)   Space: O(1) (at most 26 keys per map)
 * First solved: 2026-12-22 (assisted)
 * Redo: 2026-12-28, passed: own approach in ~15 min; fixed NPE from get(1) in the else branch
 */

package arrays_hashing;

import java.util.HashMap;

public class ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character, Integer> sMap = new HashMap<>();
        HashMap<Character, Integer> tMap = new HashMap<>();

        for(int i = 0; i<s.length(); i++){
            if(sMap.containsKey(s.charAt(i))){
                sMap.put(s.charAt(i), sMap.get(s.charAt(i))+1);
            }else{
                sMap.put(s.charAt(i), 1);
            }

            if(tMap.containsKey(t.charAt(i))){
                tMap.put(t.charAt(i), tMap.get(t.charAt(i))+1);
            }else{
                tMap.put(t.charAt(i), 1);
            }
        }
        if(sMap.equals(tMap)){
            return true;
        }
        return false;
    }
}
