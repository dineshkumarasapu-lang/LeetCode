// LeetCode: Shuffle the Array
// URL: https://leetcode.com/problems/shuffle-the-array/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] ans=new int[2*n];
        int s=0;
          int mid=n;
        for(int i=0;i<n;i++){ 
            ans[s++]=nums[i];
            ans[s++]=nums[mid+i];
        }
        
        return ans;
    }
}