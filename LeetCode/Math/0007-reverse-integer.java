// LeetCode: Reverse Integer
// URL: https://leetcode.com/problems/reverse-integer/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int reverse(int x) {
        int s=x;
        int t=0;
        int rem;
        int rev = 0;
        if(x<0){
            x=-(x);
            t=x;
        }
        while (x > 0) {
            rem = x % 10;
            if (rev > Integer.MAX_VALUE / 10) {
                return 0;
            }
            rev = rev * 10 + rem;
            x = x / 10;
        }
        if((s+t) == 0){
            return -rev;
        }
        return rev;
    }
}