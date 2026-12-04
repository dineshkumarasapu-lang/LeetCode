// LeetCode: Maximum Difference Between Increasing Elements
// URL: https://leetcode.com/problems/maximum-difference-between-increasing-elements/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int maximumDifference(int[] nums) {
        int count = Integer.MIN_VALUE;
        for(int i=0;i<nums.length-1;i++){
         for(int j=i+1;j<nums.length;j++){
             if(nums[i] < nums[j]){
        int max=nums[j]-nums[i]; 
             if(max>count){
                 count=max;
             }
         }
         }
        }
        if(count==Integer.MIN_VALUE ){
            return -1;
        }
        return count;
    }
}