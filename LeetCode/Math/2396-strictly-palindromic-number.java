// LeetCode: Strictly Palindromic Number
// URL: https://leetcode.com/problems/strictly-palindromic-number/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public boolean isStrictlyPalindromic(int n) {
        boolean w=true;
        for(int i=2;i<=n-2;i++){
            int r=0;
            int s=0;
            int a=0;
            int place=1;
            while(n>0){
                 r=n%i;
                 a+= r * place;
                 place *= 10;
                 n=n/i;
            }
            while(a>0){
                 r=a%10;
                 s=s*10+r;
                 a=a/10;
            }
            if(a!=s){
                w = false;
            }
        }
        return w;
    }
}