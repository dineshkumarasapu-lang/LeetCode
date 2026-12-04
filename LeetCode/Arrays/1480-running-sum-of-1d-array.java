// LeetCode: Running Sum of 1d Array
// URL: https://leetcode.com/problems/running-sum-of-1d-array/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] runningSum(int[] nums) {
        int[] ans=new int[nums.length];
        int d=0;
        int s=0;
        for(int i=0;i<nums.length;i++){
            s=s+nums[i];
            ans[d++]=s;
        }
        return ans;
    }
}