package warmups;

/*
 * 344. Reverse String — https://leetcode.com/problems/reverse-string/
 * Pattern:  two pointers (swap from both ends)
 * Approach: swap s[i] with s[n-1-i] for the first half
 * Time: O(n)   Space: O(1)
 * Date: 2026-12-07   Assisted: no
 */
public class ReverseString {
    public void reverseString(char[] s) {
        for(int i = 0; i < s.length/2; i++){
            char temp = s[i];
            s[i] = s[s.length - 1 - i];
            s[s.length - 1 - i] = temp;
        }
    }
}