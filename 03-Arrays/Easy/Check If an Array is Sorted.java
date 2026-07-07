/*
 * Problem: Check if Array Is Sorted and Rotated
 * Difficulty: Easy
 * Sheet Link: https://takeuforward.org/data-structure/check-if-an-array-is-sorted
 * Code Link: https://leetcode.com/problems/check-if-array-is-sorted-and-rotated
 *
 * Intuition:
 * Count how many times the increasing order breaks. If it breaks more than once, the array is not sorted; otherwise, it is sorted.
 *
 * Approach:
 * 1. Initialize a variable `count = 0` to track how many times the increasing order breaks.
 * 2. Compare the first and last elements.
 *    - If `nums[0] < nums[n - 1]`, increment `count`.
 *    - This indicates that the break between the last and first element is invalid for a
 *      sorted and rotated array.
 * 3. Traverse the array from index `1` to `n - 1`.
 *    - If `nums[i] < nums[i - 1]`, increment `count`.
 *    - This means the increasing order breaks at index `i`.
 * 4. After traversing the array:
 *    - If `count <= 1`, return `true`.
 *    - Otherwise, return `false`.
 *
 * Time Complexity: O(n)  — Normal Iteration over whole array
 * Space Complexity: O(1)   — only count variable
 */

class Solution {
    public boolean check(int[] nums) {
        int count=0;
        if(nums[0] < nums[nums.length-1]){
            count++;
        }
        for(int i=1;i<nums.length;i++){
            if(nums[i]<nums[i-1]){
                count++;
            }
        }
        return count<=1;
    }
}

/*
For only check sorted array:

    for (int i = 1; i < n; i++) {
        if (arr[i] < arr[i - 1])  // If any element is smaller than the previous one, return false
            return false;
    }
    return true;
    
*/