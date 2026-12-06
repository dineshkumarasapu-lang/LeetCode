// LeetCode: Minimum Number of Operations to Move All Balls to Each Box
// URL: https://leetcode.com/problems/minimum-number-of-operations-to-move-all-balls-to-each-box/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int[] minOperations(String boxes) {
        int[] ans = new int[boxes.length()];

        for (int i = 0; i < boxes.length(); i++) {
            int b = 0;

            for (int j = 0; j < boxes.length(); j++) {
                if (boxes.charAt(j) == '1') {
                    int a = Math.abs(i - j);
                    b += a;
                }
            }

            ans[i] = b;
        }

        return ans;
    }
}