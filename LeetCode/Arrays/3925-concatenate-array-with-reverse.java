// LeetCode: Concatenate Array With Reverse
// URL: https://leetcode.com/problems/concatenate-array-with-reverse/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] concatWithReverse(int[] nums) {
        int[] ans = new int[nums.length * 2];

    for (int i = 0; i < nums.length; i++) {
        ans[i] = nums[i];
        ans[nums.length + i] = nums[nums.length - 1 - i];
    }

    return ans;
}
}