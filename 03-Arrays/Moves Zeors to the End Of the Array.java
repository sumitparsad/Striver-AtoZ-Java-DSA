/*
 * Problem: Left Rotate Array by K Places
 * Difficulty: Medium
 * Sheet Link: https://takeuforward.org/data-structure/move-all-zeros-to-the-end-of-the-array
 * Code Link: https://leetcode.com/problems/move-zeroes
 *
 * Intuition:
 * The first zero marks the earliest position where the next non-zero element
 * should be placed. Traverse the remaining array, and whenever a non-zero
 * element is found, swap it with the first zero. After the swap, that zero
 * position is filled, so the next index becomes the next candidate zero
 * position. Repeating this process preserves the relative order of non-zero
 * elements while moving all zeroes to the end.
 *
 * Approach:
 * 1. Find the index of the first zero in the array.
 * 2. If no zero exists, return since the array is already in the required state.
 * 3. Traverse the array from the next index after the first zero.
 * 4. Whenever a non-zero element is found:
 *    - Move it to the current zero position.
 *    - Replace its original position with `0`.
 *    - Increment the zero pointer, as that position is now occupied by a non-zero element.
 * 5. Continue until the end of the array. All non-zero elements remain in their
 *    original order, and all zeroes are shifted to the end.
 *
 * Time Complexity: O(n)  — At most two linear traversals.
 * Space Complexity: O(1) — In-place rearrangement.
 */

class Solution {
    public void moveZeroes(int[] nums) {
        int i=0;
        // find first zero element index
        while(i<nums.length && nums[i]!=0)i++;
        // if no zero found
        if(i>nums.length-1) return;
        // start from next to zero number
        for(int j=i+1;j<nums.length;j++){
            if(nums[j]!=0){
                nums[i] = nums[j];
                nums[j] = 0;
                i++;
            }
        }
    }
}