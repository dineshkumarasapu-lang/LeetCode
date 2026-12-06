// LeetCode: Palindrome Number
// URL: https://leetcode.com/problems/palindrome-number/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) return false;

        int original = x, rev = 0;

        while (x > 0) {
            rev = rev * 10 + x % 10;
            x /= 10;
        }

        return original == rev;
    }
}