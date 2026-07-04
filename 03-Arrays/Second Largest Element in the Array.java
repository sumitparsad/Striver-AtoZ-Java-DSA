/*
 * Problem: Second Largest Element in the Array
 * Difficulty: Easy
 * Sheet Link: https://takeuforward.org/data-structure/find-second-smallest-and-second-largest-element-in-an-array
 * Code Link: https://www.geeksforgeeks.org/problems/second-largest3735/1
 *
 * Intuition:
 * Iterate over the whole array and keep track of largest and second largest both till that current element
 * in the end you will have the second largest element
 *
 * Approach:
 * 1. create a variable largest and secondLargest with minimum value ex: -1 or Integer.MIN_VALUE
 * 2. Iterate over the array and if current elment is greater than largest, update secondLargest to largest and largest to current element 
 * 3. else if current element is greater than secondLargest but not largest then update secondLargest
 * 4. return secondLargest after completing Iteration 
 *
 * Time Complexity: O(n)  — Normal Iteration over whole array
 * Space Complexity: O(1)   — only largest, secondLargest variable
 */

class Solution {
    public int getSecondLargest(int[] arr) {
        // code here
        int largest = -1, secondLargest = -1;
        for(int i:arr){
            if(i>largest){
                secondLargest=largest;
                largest=i;
            }
            else if(i>secondLargest && i!=largest){
                secondLargest=i;
            }
        }
        return secondLargest;
    }
}