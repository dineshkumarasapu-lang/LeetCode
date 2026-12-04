// LeetCode: Container With Most Water
// URL: https://leetcode.com/problems/container-with-most-water/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int maxArea(int[] height) {
        int s = 0;
        int left = 0;
        int right = height.length - 1;
        while (left < right) {
int area = (right - left) * Math.min(height[left], height[right]);
            if (area > s) {
                s = area;
            }
        if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return s;
    }
}