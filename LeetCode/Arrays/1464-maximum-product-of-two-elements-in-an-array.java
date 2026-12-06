// LeetCode: Maximum Product of Two Elements in an Array
// URL: https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int maxProduct(int[] nums) {
        int left=0;
        int max=Integer.MIN_VALUE;
        int high=nums.length-1;
        while(left<high){
           int right=nums.length-1;
            while(left!=right){
                int ans=(nums[left] - 1) * (nums[right] - 1);
                if(max<ans){
                    max=ans;
                }
                right--;
            }
            left++;
        }
        return max;
    }
}