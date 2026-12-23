/*
 * 242. Valid Anagram — https://leetcode.com/problems/valid-anagram/
 * Pattern:  hashing (character counts)
 * Approach: count each letter of s and t in two HashMaps; anagrams iff every count matches
 * Time: O(n)   Space: O(1) — at most 26 keys per map
 * Date: 2026-12-22   Assisted: yes (map methods, Integer .equals trap)
 */

package arrays_hashing;

import java.util.HashMap;

public class ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        HashMap<Character, Integer> h1 = new HashMap<>();
        HashMap<Character, Integer> h2 = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            if(h1.containsKey(s.charAt(i))){
                int count = h1.get(s.charAt(i));
                h1.put(s.charAt(i), count + 1);
            }else{
                h1.put(s.charAt(i), 1);
            }

            if(h2.containsKey(t.charAt(i))){
                int count = h2.get(t.charAt(i));
                h2.put(t.charAt(i), count + 1);
            }else{
                h2.put(t.charAt(i), 1);
            }
        }
        if(h1.size() != h2.size()){
            return false;
        }

        for (Character c : h1.keySet()) {
            if(!h2.containsKey(c) || !h1.get(c).equals(h2.get(c))){
                return false;
            }

        }
        return true;
    }
}
