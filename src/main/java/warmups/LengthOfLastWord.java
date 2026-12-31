/*
 * 58. Length of Last Word — https://leetcode.com/problems/length-of-last-word/
 * Pattern:  string traversal (scan from the end)
 * Approach: walk backwards; skip trailing spaces while len is 0; count letters until the next space
 * Time: O(n)   Space: O(1)
 * First solved: 2026-12-07 (assisted)
 * Redo: 2026-12-30, passed: own approach; fixed my own errors by running the code
 */

package warmups;

public class LengthOfLastWord {
    public int lengthOfLastWord(String s) {

        int len = 0;
        for(int i = s.length()-1; i>=0; i--){
            if(s.charAt(i) == ' ' && len < 1){
                continue;
            }else if(s.charAt(i) == ' ' ){
                return len;
            } else{
                len++;
            }
        }
        return len;

    }
}
