/*
 * Problem: Majority Element
 * Difficulty: Easy
 * Algorithm: Boyer-Moore Voting Algorithm
 * Sheet Link: https://takeuforward.org/data-structure/find-the-majority-element-that-occurs-more-than-n-2-times
 * Code Link: https://leetcode.com/problems/majority-element/
 *
 * Intuition:
 * Since the majority element appears more than n/2 times, it cannot be
 * completely canceled out by all the other elements combined. Treat every
 * different element as a vote against the current candidate. Matching elements
 * increase the vote count, while different elements decrease it. Whenever the
 * vote count becomes 0, choose the current element as the new candidate. By the
 * end of the traversal, the remaining candidate is guaranteed to be the majority
 * element.
 *
 * Approach:
 * 1. Initialize `candidate` and `count = 0`.
 * 2. Traverse the array:
 *    - If `count == 0`, choose the current element as the new candidate.
 *    - If the current element equals the candidate, increment `count`.
 *    - Otherwise, decrement `count` (cancel one vote).
 * 3. After the traversal, `candidate` is the majority element.
 *
 * Time Complexity: O(n)  — Single traversal of the array.
 * Space Complexity: O(1) — Only two variables are used.
 */

class Solution {
    public int majorityElement(int[] nums) {
        int candidate=0, count=0;
        for(int i:nums){
            // reset if count becomes 0
            if(count==0){
                candidate=i;
            }

            if(i==candidate){
                count++;
            }
            else{
                count--;
            }
        }
        return candidate;
    }
}