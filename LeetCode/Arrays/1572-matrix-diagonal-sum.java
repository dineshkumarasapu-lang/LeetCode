// LeetCode: Matrix Diagonal Sum
// URL: https://leetcode.com/problems/matrix-diagonal-sum/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int diagonalSum(int[][] mat) {
        int s=0;
        int mid=mat.length/2;
        for(int i=0;i<mat.length;i++){
        for(int j=0;j<mat[i].length;j++){
            if(i==j){
        s+=mat[i][j]+mat[i][mat.length-1-j];
             }
        }
        }
        if(mat.length%2==0){
        return s;
        }else{
        return s-mat[mid][mid];
        }
    }
}