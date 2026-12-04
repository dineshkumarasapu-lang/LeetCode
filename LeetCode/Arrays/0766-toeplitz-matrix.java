// LeetCode: Toeplitz Matrix
// URL: https://leetcode.com/problems/toeplitz-matrix/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean diagonal(int[][] matrix,int x,int y){
        int r=matrix.length;
        int c=matrix[0].length;
        int i=x;
        int j=y;
        int temp=matrix[i][j];
        boolean valid=true;
        while(i<r && j<c){
            if(matrix[i][j]!=temp){
                valid=false;
            }
            i++;
            j++;
        }
        return valid;
    }
    public boolean isToeplitzMatrix(int[][] matrix) {
        boolean ans=true;
        for(int j=0;j<matrix[0].length;j++){
            boolean temp=diagonal(matrix,0,j);
            if(temp==false){
                ans=false;
            }
        }
        for(int i=0;i<matrix.length;i++){
            boolean temp=diagonal(matrix,i,0);
            if(temp==false){
                ans=false;
            }
        }
    return ans;
    }
}