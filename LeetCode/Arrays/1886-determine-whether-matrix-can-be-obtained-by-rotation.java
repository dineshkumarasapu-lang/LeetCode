// LeetCode: Determine Whether Matrix Can Be Obtained By Rotation
// URL: https://leetcode.com/problems/determine-whether-matrix-can-be-obtained-by-rotation/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean findRotation(int[][] mat, int[][] target) {

        int n = mat.length;

        for (int r = 0; r < 4; r++) {

            int[][] ans = new int[n][n];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    ans[j][n - 1 - i] = mat[i][j];
                }
            }

            boolean flag = true;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (ans[i][j] != target[i][j]) {
                        flag = false;
                        break;
                    }
                }
                if (!flag) {
                    break;
                }
            }

            if (flag) {
                return true;
            }

            mat = ans;
        }

        return false;
    }
}