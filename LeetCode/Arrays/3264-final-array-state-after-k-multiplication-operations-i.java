// LeetCode: Final Array State After K Multiplication Operations I
// URL: https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-i/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        
        while(k>0){
            int d=0;
            int s=Integer.MAX_VALUE;
        for( int i=0;i<nums.length;i++){
            if(nums[i]<s){
                s=nums[i];
                d=i;
            }
        }
            nums[d]=nums[d]*multiplier;
            k--;
        }
        return nums;
    }
}