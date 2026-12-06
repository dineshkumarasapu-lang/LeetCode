// LeetCode: Lucky Numbers in a Matrix
// URL: https://leetcode.com/problems/lucky-numbers-in-a-matrix/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < matrix.length; i++) {
            int m = Integer.MAX_VALUE;
            int a = i;
            int b = 0;

            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] < m) {
                    m = matrix[i][j];
                    b = j;
                }
            }

            int max = Integer.MIN_VALUE;
            for (int k = 0; k < matrix.length; k++) {
                if (matrix[k][b] > max) {
                    max = matrix[k][b];
                }
            }

            if (max == m) {
                list.add(m);
            }
        }

        return list;
    }
}