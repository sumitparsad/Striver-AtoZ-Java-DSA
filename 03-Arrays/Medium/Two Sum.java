/*
 * Problem: Two Sum
 * Difficulty: Easy
 * Sheet Link: https://takeuforward.org/data-structure/two-sum-check-if-a-pair-with-given-sum-exists-in-array
 * Code Link: https://leetcode.com/problems/two-sum/
 *
 * Intuition:
 * For every element, the other number needed to reach the target is
 * `target - currentElement`. Instead of searching the remaining array
 * every time, store previously visited elements in a HashMap. If the
 * required complement already exists in the map, the answer is found.
 *
 * Approach:
 * 1. Initialize a HashMap to store each element and its index.
 * 2. Traverse the array.
 * 3. For the current element, calculate `complement = target - nums[i]`.
 * 4. If the complement exists in the map, return its index and the current index.
 * 5. Otherwise, store the current element and its index in the map.
 * 6. Continue until a valid pair is found.
 *
 * Time Complexity: O(n)  — Single traversal with O(1) average HashMap lookup.
 * Space Complexity: O(n) — HashMap stores previously visited elements.
 */

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int rem=target-nums[i];
            if(map.containsKey(rem)){
                return new int[]{map.get(rem),i};
            }
            map.put(nums[i],i);
        }
        return new int[]{-1,-1};
    }
}