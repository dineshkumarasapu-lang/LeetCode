// LeetCode: Find the Degree of Each Vertex
// URL: https://leetcode.com/problems/find-the-degree-of-each-vertex/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] findDegrees(int[][] matrix) {
        int[] ans=new int[matrix.length];
        for(int i=0;i<matrix.length;i++){
            int max=0;
        for(int j=0;j<matrix[i].length;j++){
            max+=matrix[i][j];
        }
            ans[i]=max;
        }
        return ans;
    }
}