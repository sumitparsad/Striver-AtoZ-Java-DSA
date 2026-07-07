/*
 * Problem: Left Rotate Array by K Places
 * Difficulty: Medium
 * Sheet Link: https://takeuforward.org/data-structure/rotate-array-by-k-elements
 * Code Link: https://leetcode.com/problems/rotate-array
 *
 * Intuition:
 * Rotating the array means taking the last `k` elements and placing them at the
 * beginning while keeping the order of both parts unchanged.
 *
 * Instead of shifting elements one by one, think of the array as two parts:
 *   [ first n-k elements | last k elements ]
 *
 * The goal is to swap these two parts while preserving their internal order.
 * Reversal is the trick that lets us swap the positions of the two parts and
 * then restore the correct order, all in-place.
 *
 * Approach:
 * 1. Compute `k = k % n` since rotating by `n` (or its multiples) gives the same array.
 * 2. Reverse the entire array so the last `k` elements come to the front.
 * 3. Reverse the first `k` elements to restore their original order.
 * 4. Reverse the remaining `n - k` elements to restore their original order.
 * 5. The array is now rotated to the right by `k` positions.
 * 
 * Notes:
 * For Right Rotation:
 * 1. Reverse the entire array.
 * 2. Reverse the first `k` elements.
 * 3. Reverse the remaining `n - k` elements.
 *
 * For Left Rotation:
 * 1. Reverse the first `k` elements.
 * 2. Reverse the remaining `n - k` elements.
 * 3. Reverse the entire array.
 *
 * Time Complexity: O(n)  — Three reversals, each taking linear time.
 * Space Complexity: O(1) — In-place rotation using only a temporary variable.
 */

class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        if(n==0 || k==0) return;
        k = k % n;
        reverse(nums,0,n-1);
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);
    }
    public void reverse(int[] nums,int start, int end){
        while(start<end){
            int temp=nums[start];
            nums[start]=nums[end];
            nums[end]=temp;
            start++;
            end--;
        }
    }
}