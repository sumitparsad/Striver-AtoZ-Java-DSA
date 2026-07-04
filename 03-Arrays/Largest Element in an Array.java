/*
 * Problem: Largest Element in an Array
 * Difficulty: Easy
 * Sheet Link: https://takeuforward.org/data-structure/find-the-largest-element-in-an-array
 * Code Link: https://www.geeksforgeeks.org/problems/largest-element-in-array4009/1
 *
 * Intuition:
 * Iterate over the whole array and keep track of maximum integer till that current element
 * in the end you will have the max element
 *
 * Approach:
 * 1. create a variable res with minimum value ex: Integer.MIN_VALUE
 * 2. Iterate over the array and update res with max(current element, res)
 * 3. return res 
 *
 * Time Complexity: O(n)  — Normal Iteration over whole array
 * Space Complexity: O(1)   — only res variable
 */

class Solution {
    public static int largest(int[] arr) {
        // code here
        int res = Integer.MIN_VALUE;
        for(int i:arr){
            res = Math.max(i,res);
        }
        return res;
    }
}
