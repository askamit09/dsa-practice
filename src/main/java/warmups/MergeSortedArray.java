
/*
 * 88. Merge Sorted Array — https://leetcode.com/problems/merge-sorted-array/
 * Pattern:  two pointers, merge from the back
 * Approach: compare the last real numbers of nums1 and nums2; write the bigger one at the end of nums1; repeat while nums2 has numbers
 * Time: O(m + n)   Space: O(1)
 * Date: 2026-12-10   Assisted: yes (needed the fill-from-the-back idea and the loop condition)
 */

package warmups;

public class MergeSortedArray {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = m + n - 1;
        int k = n - 1;

        while(k >= 0){
            if(i >= 0 && nums1[i] > nums2[k]){
                nums1[j] = nums1[i];
                i--;
                j--;
            }else{
                nums1[j] = nums2[k];
                k--;
                j--;
            }
        }
    }


}
