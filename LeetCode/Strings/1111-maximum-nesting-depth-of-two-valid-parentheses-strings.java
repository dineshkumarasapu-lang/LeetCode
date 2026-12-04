// LeetCode: Maximum Nesting Depth of Two Valid Parentheses Strings
// URL: https://leetcode.com/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        int[] ans = new int[seq.length()];
        int depth = 0;
     for (int i = 0; i < seq.length(); i++) {
            if (seq.charAt(i) == '(') {
                depth++;
                ans[i] = (depth + 1) % 2;
            } else {
                ans[i] = (depth + 1) % 2;
                depth--;
            }
        }

        return ans;
    }
}