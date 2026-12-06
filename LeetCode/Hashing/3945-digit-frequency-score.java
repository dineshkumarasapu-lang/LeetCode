// LeetCode: Digit Frequency Score
// URL: https://leetcode.com/problems/digit-frequency-score/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int digitFrequencyScore(int n) {
        int s=0;
        while(n>0){
            int r=n%10;
            s=s+r;
            n=n/10;
        }
        return s;
    }
}