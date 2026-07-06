/*
 * Problem: Longest Subarray with Sum equal to k
 * Difficulty: Easy
 * Sheet Link: https://takeuforward.org/data-structure/longest-subarray-with-given-sum-k
 *             and
 *             https://takeuforward.org/data-structure/length-of-the-longest-subarray-with-zero-sum
 * Code Link: https://www.geeksforgeeks.org/problems/longest-sub-array-with-sum-k0809/1
 *
 * Intuition:
 * Every element except one appears exactly twice. XOR has the property that a
 * number XOR itself is 0, and XOR with 0 leaves the number unchanged.
 * Therefore, XORing all elements cancels out the duplicate numbers, leaving
 * only the element that appears once.
 *
 * Approach:
 * 1. Initialize a variable `xor = 0`.
 * 2. Traverse the array and XOR every element with `xor`.
 * 3. Duplicate elements cancel each other (`x ^ x = 0`).
 * 4. After the traversal, `xor` contains the element that appears only once.
 * 5. Return `xor`.
 *
 * Time Complexity: O(n)  — Single traversal of the array.
 * Space Complexity: O(1) — Only one variable is used.
 */

class Solution {
    public int singleNumber(int[] nums) {
        int xor=0;
        for(int i:nums){
            xor^=i;
        }
        return xor;
    }
}