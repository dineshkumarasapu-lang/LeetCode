// LeetCode: Find Maximum Number of String Pairs
// URL: https://leetcode.com/problems/find-maximum-number-of-string-pairs/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        int count = 0;

        for (int i = 0; i < words.length - 1; i++) {
            String s = words[i];

            for (int j = i + 1; j < words.length; j++) {
                String d = words[j];
                String a = "";

    for(int k = d.length() - 1; k >= 0; k--) {
                    a = a + d.charAt(k);
                }

                if (s.equals(a)) {
                    count++;
                }
            }
        }

        return count;
    }
}