// LeetCode: Valid Digit Number
// URL: https://leetcode.com/problems/valid-digit-number/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean validDigit(int n, int x) {
        boolean found = false;
        while (n > 9) {
            int rem = n % 10;
            if (rem == x) {
                found = true;
            }
            n = n / 10;
        }
        return found && n != x;
    }
}