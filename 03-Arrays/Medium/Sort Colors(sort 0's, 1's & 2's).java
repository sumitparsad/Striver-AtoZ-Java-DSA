/*
 * Problem: Sort Colors (Sort 0's, 1's & 2's)
 * Difficulty: Medium
 * Algorithm: Dutch National Flag Algorithm (Three Pointers)
 * Sheet Link: https://takeuforward.org/data-structure/sort-an-array-of-0s-1s-and-2s
 * Code Link: https://leetcode.com/problems/sort-colors/
 *
 * Intuition:
 * Divide the array into four regions:
 * - [0 ... low-1]     -> 0s
 * - [low ... mid-1]   -> 1s
 * - [mid ... high]    -> Unknown elements
 * - [high+1 ... n-1]  -> 2s
 *
 * Process only the unknown region. For each element, move it to its correct
 * region (0, 1, or 2), which gradually shrinks the unknown region. Once the
 * unknown region becomes empty, the entire array is sorted.
 *
 * Approach:
 * 1. Initialize three pointers: `low`, `mid`, and `high`.
 * 2. While `mid <= high`:
 *    - If `nums[mid] == 0`, swap it with `nums[low]`, then increment both
 *      `low` and `mid`.
 *    - If `nums[mid] == 1`, it is already in the correct region, so increment `mid`.
 *    - If `nums[mid] == 2`, swap it with `nums[high]` and decrement `high`.
 *      Do not increment `mid` because the swapped element is still unprocessed.
 * 3. Repeat until the unknown region becomes empty.
 *
 * Time Complexity: O(n)  — Single traversal of the array.
 * Space Complexity: O(1) — In-place sorting.
 */

class Solution {
    public void sortColors(int[] nums) {
        int n=nums.length;
        int low=0,mid=0,high=n-1;
        while(mid<=high){
            if(nums[mid]==0){
                swap(nums,low,mid);
                low++;
                mid++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else{
                swap(nums,mid,high);
                high--;
            }
        }
    }
    public void swap(int[] nums,int i,int j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}