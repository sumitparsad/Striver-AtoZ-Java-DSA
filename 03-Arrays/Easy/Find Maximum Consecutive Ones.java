/*
 * Problem: Find Maximum Consecutive Ones
 * Difficulty: Easy
 * Sheet Link: https://takeuforward.org/data-structure/count-maximum-consecutive-ones-in-the-array
 * Code Link: https://leetcode.com/problems/max-consecutive-ones/
 *
 * Intuition:
 * Consecutive ones form a continuous streak. Keep counting the current streak
 * of ones. Whenever a zero is encountered, the streak breaks, so reset the
 * count. Throughout the traversal, keep track of the maximum streak seen so far.
 *
 * Approach:
 * 1. Initialize two variables:
 *    - `currCount` to store the current consecutive ones.
 *    - `maxCount` to store the maximum consecutive ones found so far.
 * 2. Traverse the array:
 *    - If the current element is `1`, increment `currCount` and update `maxCount`.
 *    - If the current element is `0`, reset `currCount` to `0` since the streak breaks.
 * 3. After the traversal, return `maxCount`.
 *
 * Time Complexity: O(n)  — Single traversal of the array.
 * Space Complexity: O(1) — Only two variables are used.
 *
 * Time Complexity: O(n)  — At most two linear traversals.
 * Space Complexity: O(1) — In-place rearrangement.
 */

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int currCount=0, maxCount=0;
        for(int i:nums){
            if(i==1){
                currCount++;
                maxCount=Math.max(currCount,maxCount);
            }
            else{
                currCount=0;
            }
        }
        return maxCount;
    }
}