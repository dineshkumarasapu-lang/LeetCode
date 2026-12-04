// LeetCode: Jewels and Stones
// URL: https://leetcode.com/problems/jewels-and-stones/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int count = 0;

        for (int i = 0; i < stones.length(); i++) {
            for (int j = 0; j < jewels.length(); j++) {
                if (stones.charAt(i) == jewels.charAt(j)) {
                    count++;
                }
            }
        }

        return count;
    }
}