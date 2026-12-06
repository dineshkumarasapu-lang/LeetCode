// LeetCode: Richest Customer Wealth
// URL: https://leetcode.com/problems/richest-customer-wealth/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int maximumWealth(int[][] accounts) {
        int max=0;
        for(int i=0;i<accounts.length;i++){
            int s=0;
        for(int j=0;j<accounts[i].length;j++){
            s=s+accounts[i][j];
        }
            if(max<s){
                max=s;
            }
        }
        return max;
    }
}