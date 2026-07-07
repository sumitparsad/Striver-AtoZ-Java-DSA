/*
 * Problem: Print Subarray with Maximum Subarray Sum
 * Difficulty: Medium
 * Algorithm: Kadane's Algorithm
 * Sheet Link: https://takeuforward.org/data-structure/kadanes-algorithm-maximum-subarray-sum-in-an-array
 *
 * Intuition:
 * A negative running sum can only decrease the sum of any future subarray.
 * So, whenever the current sum becomes negative, discard it and start a new
 * subarray from the next element. Along with the maximum sum, keep track of
 * the starting and ending indices whenever a better subarray is found.
 *
 * Approach:
 * 1. Initialize `currSum = 0`, `maxSum = Integer.MIN_VALUE`,
 *    `currStart = 0`, and `start`, `end` to store the answer.
 * 2. Traverse the array:
 *    - Add the current element to `currSum`.
 *    - If `currSum` is greater than `maxSum`, update `maxSum` and store
 *      the current subarray boundaries (`currStart` and current index).
 *    - If `currSum` becomes negative, reset it to `0` and set
 *      `currStart = currentIndex + 1` since the next element could start
 *      a better subarray.
 * 3. After the traversal, return the elements between `start` and `end`.
 *
 * Time Complexity: O(n)  — Single traversal to find the subarray + O(k) to build the answer.
 * Space Complexity: O(k) — For storing the resulting subarray, where `k` is its length.
 */

class Solution {
    public ArrayList<Integer> findSubarray(int arr[]) {
        // code here
        int sum=Integer.MIN_VALUE, start=-1, end=-1;
        int currSum=0, currStart=0;
        for(int i=0; i<arr.length; i++){
            currSum += arr[i];

            if (currSum > sum) {
                sum = currSum;
                start = currStart;
                end = i;
            }
            
            if (currSum < 0) {
                currSum = 0;
                currStart = i + 1;
            }
        }
        
        ArrayList<Integer> res=new ArrayList<>();
        for(int i=start; i<=end; i++){
            res.add(arr[i]);
        }
        return res;
    }
}