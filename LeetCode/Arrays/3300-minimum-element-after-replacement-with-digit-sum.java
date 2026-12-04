// LeetCode: Minimum Element After Replacement With Digit Sum
// URL: https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int minElement(int[] nums) {
    int min = Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            int s=0;
            while(nums[i]>0){
                int r=nums[i]%10;
                s=s+r;
                nums[i]=nums[i]/10;
            }
            if(s<min){
                min=s;
            }
        }
        return min;
    }
}