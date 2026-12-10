// LeetCode: Count Dominant Elements
// URL: https://leetcode.com/problems/count-dominant-elements/
// Difficulty: Easy
// Synced by CodeSync AI

class Solution {
    public int countDominantElements(int[] nums) {

        int count = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {

            if (n == 1) {
                count++;
            }
            else if (i == 0) {
                if (nums[i] >= nums[i + 1]) {
                    count++;
                }
            }
            else if (i == n - 1) {
                if (nums[i] >= nums[i - 1]) {
                    count++;
                }
            }
            else {
                int sum = nums[i - 1] + nums[i + 1];

                if (2 * nums[i] >= sum) {
                    count++;
                }
            }
        }

        return count;
    }
}
