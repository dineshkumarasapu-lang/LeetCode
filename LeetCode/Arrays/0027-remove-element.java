// LeetCode: Remove Element
// URL: https://leetcode.com/problems/remove-element/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int removeElement(int[] nums, int val) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
            nums[count]=nums[i];
                count++;
            }
        }
        return count;
    }
}