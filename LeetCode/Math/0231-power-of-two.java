// LeetCode: Power of Two
// URL: https://leetcode.com/problems/power-of-two/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean isPowerOfTwo(int n) {
        int r=1;
        int count=0;
        int s=n;
        while(n>1){
            count++;
           n=n/2;
        }
        for(int i=0;i<count;i++){
            r=r*2;
        }
        if(s==r){
            return true;
        }
        return false;
    }
}