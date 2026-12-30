// LeetCode: Find the Index of the First Occurrence in a String
// URL: https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int strStr(String haystack, String needle) {
        if (needle.length() == 0) {
            return 0;
        }
        int left = 0;
        int right = 0;
        while (left < haystack.length() && right < needle.length()) {

            if (haystack.charAt(left) != needle.charAt(right)) {
                left = left - right + 1;
                right = 0;
            } else {
                left++;
                right++;
            }
        }
        if (right == needle.length()) {
            return left - right;
        }
        return -1;
    }
}