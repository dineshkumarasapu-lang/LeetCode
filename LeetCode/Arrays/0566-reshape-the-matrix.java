// LeetCode: Reshape the Matrix
// URL: https://leetcode.com/problems/reshape-the-matrix/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;

        if (m * n != r * c) {
            return mat;
        }

        int[][] a = new int[r][c];

        for (int i = 0; i < m * n; i++) {
        a[i / c][i % c] = mat[i / n][i % n];
        }

        return a;
    }
}