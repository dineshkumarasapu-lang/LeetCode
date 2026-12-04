// LeetCode: Reverse Degree of a String
// URL: https://leetcode.com/problems/reverse-degree-of-a-string/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int reverseDegree(String s) {
        int sum=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            int r='z'-c+1;
            int a=r*(i+1);
            sum+=a;
        }
        return sum;
    }
}