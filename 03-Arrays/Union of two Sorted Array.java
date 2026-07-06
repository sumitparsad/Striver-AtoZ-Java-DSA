/*
 * Problem: Union of two Sorted Array
 * Difficulty: Easy
 * Sheet Link: https://takeuforward.org/data-structure/union-of-two-sorted-arrays
 * Code Link: https://www.geeksforgeeks.org/problems/union-of-two-sorted-arrays-1587115621/1
 *
 * Intuition:
 * Since both arrays are already sorted, process them together using two pointers,
 * similar to the merge step of Merge Sort. At each step, add the smaller element
 * to the answer and move its pointer. If both elements are equal, add it only
 * once and move both pointers. To avoid duplicates, add an element only if it
 * is different from the last element already present in the result.
 *
 * Approach:
 * 1. Initialize two pointers `i` and `j` for arrays `a` and `b`.
 * 2. Compare `a[i]` and `b[j]`:
 *    - If both are equal, add it once (if not already added) and move both pointers.
 *    - If `a[i] < b[j]`, add `a[i]` (if unique) and move `i`.
 *    - Otherwise, add `b[j]` (if unique) and move `j`.
 * 3. After one array is exhausted, add the remaining elements of the other array,
 *    skipping duplicates.
 * 4. The resulting list contains all unique elements in sorted order.
 *
 * Time Complexity: O(n + m)  — Each array is traversed only once.
 * Space Complexity: O(n + m) — For storing the union.
 */

class Solution {
    public static ArrayList<Integer> findUnion(int a[], int b[]) {
        // code here
        ArrayList<Integer> res=new ArrayList<>();
        int i=0,j=0;
        int n=a.length,m=b.length;
        while(i<n && j<m){
            if(a[i]==b[j]){
                if(res.isEmpty() || res.get(res.size()-1)!=a[i]){
                    res.add(a[i]);
                }
                i++;
                j++;
            }
            else if(a[i]<b[j]){
                if(res.isEmpty() || res.get(res.size()-1)!=a[i]){
                    res.add(a[i]);
                }
                i++;
            }
            else{
                if(res.isEmpty() || res.get(res.size()-1)!=b[j]){
                    res.add(b[j]);
                }
                j++;
            }
        }
        while(i<n){
            if(res.isEmpty() || res.get(res.size()-1)!=a[i]){
                    res.add(a[i]);
            }
            i++;
        }
        while(j<m){
            if(res.isEmpty() || res.get(res.size()-1)!=b[j]){
                    res.add(b[j]);
            }
            j++;
        }
        return res;
    }
}

