// LeetCode: Score of a String
// URL: https://leetcode.com/problems/score-of-a-string/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int scoreOfString(String s) {
        int sum = 0;

for (int i = 0; i < s.length()-1; i++) {
int a = s.charAt(i);
int b = s.charAt(i + 1);
int temp = Math.abs(a - b);
sum = sum + temp;
}
        return sum;
    } 
}