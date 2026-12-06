// LeetCode: Build Array from Permutation
// URL: https://leetcode.com/problems/build-array-from-permutation/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] buildArray(int[] nums) {
        int[] a=new int[nums.length];
        int s=0;
        for(int i=0;i<nums.length;i++){
            a[s++]=nums[nums[i]];
        }
        return a;
    }
}