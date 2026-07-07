/*
 * Problem: Maximum Subarray Sum
 * Difficulty: Medium
 * Algorithm: Kadane's Algorithm
 * Sheet Link: https://takeuforward.org/data-structure/kadanes-algorithm-maximum-subarray-sum-in-an-array
 * Code Link: https://leetcode.com/problems/maximum-subarray/
 *
 * Intuition:
 * A negative running sum can only decrease the sum of any future subarray.
 * Therefore, whenever the current sum becomes negative, discard it and start
 * a new subarray from the next element. While traversing, keep track of the
 * maximum subarray sum seen so far.
 *
 * Approach:
 * 1. Initialize `currSum = 0` and `maxSum = Integer.MIN_VALUE`.
 * 2. Traverse the array:
 *    - If `currSum` becomes negative, reset it to `0` since it cannot
 *      contribute to a larger subarray.
 *    - Add the current element to `currSum`.
 *    - Update `maxSum` with the maximum of `currSum` and `maxSum`.
 * 3. After the traversal, `maxSum` contains the maximum subarray sum.
 *
 * Time Complexity: O(n)  — Single traversal of the array.
 * Space Complexity: O(1) — Only two variables are used.
 */

class Solution {
    public int maxSubArray(int[] nums) {
        int currSum=0, maxSum=Integer.MIN_VALUE;
        for(int i:nums){
            if(currSum<0){
                currSum=0;
            }
            currSum+=i;
            // update maxSum
            maxSum=Math.max(currSum,maxSum);
        }
        return maxSum;
    }
}