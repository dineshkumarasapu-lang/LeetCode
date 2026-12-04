// LeetCode: Two Furthest Houses With Different Colors
// URL: https://leetcode.com/problems/two-furthest-houses-with-different-colors/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int maxDistance(int[] colors) {
        int count=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<colors.length-1;i++){
        for(int j=i+1;j<colors.length;j++){
            if(colors[i]!=colors[j]){
                count=Math.abs(i-j);
            if(count>max){
                max=count;
            }
        }
        }
        }
        return max;
    }
}