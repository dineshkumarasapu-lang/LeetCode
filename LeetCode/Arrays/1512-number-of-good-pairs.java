// LeetCode: Number of Good Pairs
// URL: https://leetcode.com/problems/number-of-good-pairs/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int numIdenticalPairs(int[] nums) {

        HashMap<Integer, Integer> d = new HashMap<>();
        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            int a = nums[i];

            if (d.containsKey(a)) {
                int freq = d.get(a);
                count = count + freq;
                d.put(a, freq + 1);
            } else {
                d.put(a, 1);
            }
        }

        return count;
    }
}