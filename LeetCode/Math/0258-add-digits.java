// LeetCode: Add Digits
// URL: https://leetcode.com/problems/add-digits/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int addDigits(int n) {
        int r=0;
        while(n>=10){
            int s=0;
            while(n>0){
                r=n%10;
                s=s+r;
                n=n/10;
            }
            n=s;
        }
        return n;
    }
}