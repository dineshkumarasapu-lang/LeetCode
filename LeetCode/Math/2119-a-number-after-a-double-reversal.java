// LeetCode: A Number After a Double Reversal
// URL: https://leetcode.com/problems/a-number-after-a-double-reversal/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean isSameAfterReversals(int num) {
        int temp=num;
        int s=0;
        int t=0;
        while(temp!=0){
            int rem=temp%10;
            s=s*10+rem;
            temp=temp/10;
        }
        int rev=s;
        while(rev!=0){
            int rem=rev%10;
            t=t*10+rem;
            rev=rev/10;
        }
        if(t!=num){
            return false;
        }
        return true;

    }
}