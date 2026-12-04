// LeetCode: Move Zeroes
// URL: https://leetcode.com/problems/move-zeroes/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public void moveZeroes(int[] nums) {
        int[] s = new int[nums.length];
        int c = 0;
     for(int i=0; i<nums.length;i++) {
        if(nums[i] != 0) {
            s[c++] = nums[i];
            }
        }
    for(int i=0; i<nums.length;i++) {
        nums[i] = s[i];
        }
    }
}