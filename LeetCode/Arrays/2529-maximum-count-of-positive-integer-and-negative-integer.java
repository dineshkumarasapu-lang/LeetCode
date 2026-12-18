// LeetCode: Maximum Count of Positive Integer and Negative Integer
// URL: https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int maximumCount(int[] nums) {
        int count=0;
        int n=nums.length;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                count++;
            }
            else if(nums[i]==0){
                n--;
            }
        }
        int top=n-count;
        int ans=Math.max(top,count);
        return ans;
    }
}