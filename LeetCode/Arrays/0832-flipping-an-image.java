// LeetCode: Flipping an Image
// URL: https://leetcode.com/problems/flipping-an-image/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int n = image.length;
        int[][] ans = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (image[i][j] == 1) {
                    image[i][j] = 0;
                } else {
                    image[i][j] = 1;
                }
                ans[i][j] = image[i][j];
            }
        }
        int[][] s = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                s[i][j] = ans[i][n - 1 - j];
            }
        }
        return s;
    }
}