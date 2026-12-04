// LeetCode: Harshad Number
// URL: https://leetcode.com/problems/harshad-number/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int s=0;
        int r;
        int z=x;
        while(x>0){
            r=x%10;
            s=s+r;
            x=x/10;
        }
        if(z%s==0){
            return s;
        }
        else{
            return -1;
        }
    }
}