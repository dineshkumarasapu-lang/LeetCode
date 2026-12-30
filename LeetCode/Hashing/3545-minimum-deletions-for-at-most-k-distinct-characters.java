// LeetCode: Minimum Deletions for At Most K Distinct Characters
// URL: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                count++;
            }
        }

        if (count <= k) {
            return 0;
        }

        Arrays.sort(freq);
        int rem = count - k;
        int min = 0;
        for (int i = 0; i < 26 && rem>0; i++) {
            if (freq[i] > 0){
            min += freq[i];
            rem--;
        }
        }
        return min;
    }
}