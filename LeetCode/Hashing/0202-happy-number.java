// LeetCode: Happy Number
// URL: https://leetcode.com/problems/happy-number/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean isHappy(int n) {
        int temp=n;
        while(temp!=1 && temp!=4){
            int s=0;
            while(temp!=0){
                int rem=temp%10;
                s=s+rem*rem;
                temp=temp/10;
            }
            temp=s;
        }
        if(temp==1){
            return true;
        }
        return false;
    }
}