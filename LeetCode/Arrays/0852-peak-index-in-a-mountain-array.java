// LeetCode: Peak Index in a Mountain Array
// URL: https://leetcode.com/problems/peak-index-in-a-mountain-array/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int max=0;
        int i=0;
        int j=arr.length-1;
        while(i<j){
            if(arr[i]<arr[j]){
                i++;
            }else{
                j--;
            }
         }
          return i;
    }
}