// LeetCode: Concatenation of Array
// URL: https://leetcode.com/problems/concatenation-of-array/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int[] res=new int[2*n];
        for(int i=0;i<n;i++){
            res[i]=nums[i];
            res[i+n]=nums[i];
        }
        return res;
    }
}