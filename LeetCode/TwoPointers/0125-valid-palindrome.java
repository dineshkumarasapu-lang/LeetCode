// LeetCode: Valid Palindrome
// URL: https://leetcode.com/problems/valid-palindrome/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public boolean isPalindrome(String s) {
        String sb = s.toUpperCase();

        boolean flag = true;
        int left = 0;
        int right = sb.length() - 1;

        while (left < right) {

            if (!Character.isLetterOrDigit(sb.charAt(left))) {
                left++;
                continue;
            }

            if (!Character.isLetterOrDigit(sb.charAt(right))) {
                right--;
                continue;
            }
            
            if (sb.charAt(left) != sb.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

    return true;
    }
}