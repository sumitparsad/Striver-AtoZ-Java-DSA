/*
 * Problem: Longest Subarray with Sum equal to k
 * Difficulty: Easy
 * Sheet Link: https://takeuforward.org/data-structure/longest-subarray-with-given-sum-k
 *             and
 *             https://takeuforward.org/data-structure/length-of-the-longest-subarray-with-zero-sum
 * Code Link: https://www.geeksforgeeks.org/problems/longest-sub-array-with-sum-k0809/1
 *
 * -------------------- Approach 1: Prefix Sum + HashMap --------------------
 * Works for both positive and negative numbers.
 *
 * Intuition:
 * Let the prefix sum till index `i` be `prefixSum`.
 * If there exists an earlier prefix sum equal to `prefixSum - k`,
 * then the elements between those two indices must sum to `k`.
 * Store the first occurrence of every prefix sum so that whenever a
 * valid subarray is found, its length is maximized.
 *
 * Approach:
 * 1. Initialize `prefixSum = 0`, `maxLen = 0`, and a HashMap to store
 *    the first occurrence of each prefix sum.
 * 2. Traverse the array while updating the prefix sum.
 * 3. If `prefixSum == k`, update `maxLen` with `i + 1`.
 * 4. Check if `prefixSum - k` exists in the map.
 *    - If it exists, update `maxLen` using the distance between the
 *      current index and the stored index.
 * 5. Store the current prefix sum only if it has not been seen before,
 *    since the first occurrence gives the longest possible subarray.
 * 6. Return `maxLen`.
 *
 * Time Complexity: O(n)  — Single traversal with O(1) average HashMap operations.
 * Space Complexity: O(n) — HashMap stores prefix sums.
 *
 *
 * ---------------------- Approach 2: Sliding Window -----------------------
 * Works only when all array elements are non-negative.
 *
 * Intuition:
 * Since every element is non-negative, expanding the window can only
 * increase (or keep) the sum, while shrinking it can only decrease
 * (or keep) the sum. This monotonic behavior allows us to find the
 * longest valid window using two pointers.
 *
 * Approach:
 * 1. Initialize a window using `left` and `right`, and maintain its sum.
 * 2. Expand the window by moving `right`.
 * 3. While the window sum is greater than `k`, shrink the window by
 *    moving `left`.
 * 4. Whenever the window sum equals `k`, update the maximum length.
 * 5. Continue until `right` reaches the end of the array.
 *
 * Time Complexity: O(n)  — Each element enters and leaves the window at most once.
 * Space Complexity: O(1)
 */

// Best solution for negatives too
// Better for only positives only (two pointer approach is better)
class Solution {
    public int longestSubarray(int[] arr, int k) {
        // code here
        HashMap<Integer,Integer> map = new HashMap<>();
        int maxLen = 0, prefixSum = 0;
        for(int i=0;i<arr.length;i++){
            prefixSum += arr[i];
            if(prefixSum == k){
                maxLen = i+1;
            }
            int target = prefixSum - k;
            if(map.containsKey(target)){
                int remIndex = map.get(target);
                maxLen = Math.max(i - remIndex, maxLen);
            }
            if(!map.containsKey(prefixSum)){
                map.put(prefixSum, i);
            }
        }
        return maxLen;
    }
}

// Best approach if array does not contains negatives 
class Solution {
    public int longestSubarray(int[] arr, int k) {
        // code here
        int left=0,right=0;
        int n=arr.length;
        if(n==0)return 0;
        
        int sum = arr[0];
        int maxLen = 0;
        while(right < n){
            
            while(sum > k && left <= right){
                sum -= arr[left];
                left++;
            }
            
            if(sum==k){
                maxLen = Math.max(right-left+1, maxLen);
            }
            
            right++;
            if(right < n){
                sum += arr[right];
            }
        }
        return maxLen;
    }
}
