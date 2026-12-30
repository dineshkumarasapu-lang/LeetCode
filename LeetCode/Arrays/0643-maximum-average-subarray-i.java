// LeetCode: Maximum Average Subarray I
// URL: https://leetcode.com/problems/maximum-average-subarray-i/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int s=0;
        double avg=0;
        for(int i=0;i<k;i++){
            s=s+nums[i];
        }
        avg=(double)s/k;
        for(int i=k;i<nums.length;i++){
            s+=nums[i]-nums[i-k];
            double max=(double)s/k;
            if(avg<max){
                avg=max;
            }
        }
        return avg;
    }
}