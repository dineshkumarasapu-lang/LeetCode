// LeetCode: Find the Highest Altitude
// URL: https://leetcode.com/problems/find-the-highest-altitude/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int largestAltitude(int[] gain) {
        int sum=0;
        int max=0;
        for(int i=0;i<gain.length;i++){
            sum=sum+gain[i];
            if(sum>max){
                max=sum;
            }
        }
        return max;
    }
}