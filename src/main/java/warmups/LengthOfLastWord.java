/*
 * 58. Length of Last Word — https://leetcode.com/problems/length-of-last-word/
 * Pattern:  string traversal from the end
 * Approach: from the last index, skip trailing spaces, then count letters until a space or the start
 * Time: O(n)   Space: O(1)
 * Date: 2026-12-08   Assisted: yes (off-by-one: i > 0 vs i >= 0)
 */

package warmups;

public class LengthOfLastWord {
    public int lengthOfLastWord(String s) {
        int length = 0;
        for(int i = s.length()-1; i >= 0; i--){
            if(length == 0 && s.charAt(i) == ' '){
                continue;
            }else if(s.charAt(i) != ' '){
                length++;
            }else{
                return length;
            }

        }
        return length;
    }
}
