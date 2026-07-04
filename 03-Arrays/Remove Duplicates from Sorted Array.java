/*
 * Problem: Remove Duplicates from Sorted Array
 * Difficulty: Easy
 * Sheet Link: https://takeuforward.org/data-structure/remove-duplicates-in-place-from-sorted-array
 * Code Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array
 *
 * Intuition:
 * Keep track of the index of the last unique element.
 * Traverse the array, and whenever you find a new unique element,
 * place it next to the last unique element and update the last unique index.
 *
 * Approach:
 * 1. Initialize a variable `i = 0` to store the index of the last unique element.
 * 2. Traverse the array from index `1`, since the first element is always unique.
 * 3. If `nums[j] != nums[i]`:
 *    - Increment `i`.
 *    - Copy the current element to `nums[i]`.
 *    - This extends the unique portion of the array.
 * 4. After the traversal, return `i + 1`, which represents the total number of unique elements.
 * 
 * Time Complexity: O(n)  — Normal Iteration over whole array
 * Space Complexity: O(1)   — only `i` variable
 */

class Solution {
    public int removeDuplicates(int[] nums) {
        int i=0; //last unique index
        for(int j=1;j<nums.length;j++){
            if(nums[j]!=nums[i]){
                i++;
                nums[i]=nums[j];
            }
        }
        return i+1;
    }
}