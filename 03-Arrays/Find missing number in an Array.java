/*
 * Problem: Find missing number in an Array
 * Difficulty: Easy
 * Code Link: https://www.geeksforgeeks.org/problems/missing-number-in-array1416/1
 *
 * Intuition:
 * There are two ways to find the missing number:
 *
 * 1. Sum Formula:
 *    The array contains numbers from 1 to n with one number missing.
 *    Calculate the expected sum of numbers from 1 to n and subtract the
 *    actual array sum. The difference is the missing number.
 *
 * 2. XOR:
 *    XOR of a number with itself is 0, and XOR with 0 leaves the number unchanged.
 *    XOR all numbers from 1 to n and all array elements together. Every common
 *    number cancels out, leaving only the missing number.
 *
 * Approach:
 * Approach 1 - Sum Formula:
 * 1. Compute the sum of all array elements.
 * 2. Calculate the expected sum using `n * (n + 1) / 2`, where `n = arr.length + 1`.
 * 3. Return `expectedSum - actualSum`.
 *
 * Approach 2 - XOR:
 * 1. Initialize `xor = 0`.
 * 2. Traverse the array:
 *    - XOR `xor` with `i + 1`.
 *    - XOR `xor` with `arr[i]`.
 * 3. XOR `xor` with `n` (`arr.length + 1`) to include the last number.
 * 4. The remaining value in `xor` is the missing number.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    int missingNum(int arr[]) {
        // code here
        
        // approach 1:
        // using math sum formula n*(n+1)
        // long sum = 0;
        // for(int i:arr){
        //     sum += i;
        // }
        // long n = arr.length+1;
        // long total = (n*(n+1))/2;
        // return (int)(total-sum);
        
        
        // approach 2:
        // xor = (1 ^ 2 ^ 4 ^ 5) ^ (1 ^ 2 ^ 3 ^ 4) ^ 5 = 3
        int xor=0;
        for(int i=0;i<arr.length;i++){
            xor^=i+1;
            xor^=arr[i];
        }
        xor^=arr.length+1;
        return xor;
    }
}