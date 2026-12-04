// LeetCode: Subtract the Product and Sum of Digits of an Integer
// URL: https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int subtractProductAndSum(int n) {
        int s=0,mul=1,r;
        while(n>0){
             r=n%10;
             s=s+r;
             mul=mul*r;
             n=n/10;
            
        }
        return mul-s;
    }
}