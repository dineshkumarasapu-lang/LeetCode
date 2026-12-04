// LeetCode: The Two Sneaky Numbers of Digitville
// URL: https://leetcode.com/problems/the-two-sneaky-numbers-of-digitville/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int[] s=new int[2];
        int d=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    s[d]=nums[i];
                    d++;
                }
            }
        }
        return s;
    }
}