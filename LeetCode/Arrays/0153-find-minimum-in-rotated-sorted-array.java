// LeetCode: Find Minimum in Rotated Sorted Array
// URL: https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int findMin(int[] nums) {
        int left = 0;
int right = nums.length - 1;
int min = nums[0];
while (left <= right) {
    if (nums[left] < min) {
        min = nums[left];
    }
    if (nums[right] < min) {
        min = nums[right];
    }

    left++;
    right--;
}
return min;
    }
}