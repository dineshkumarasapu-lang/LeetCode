// LeetCode: Smallest Index With Digit Sum Equal to Index
// URL: https://leetcode.com/problems/smallest-index-with-digit-sum-equal-to-index/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int smallestIndex(int[] nums) {
        for(int i=0;i<nums.length;i++){
            int s=0;
        while(nums[i]>0){
            int r=nums[i]%10;
            s=s+r;
            nums[i]=nums[i]/10;
        }
        if(s==i){
                return i;
            }
        }
        return -1;
    }
}