// LeetCode: Search Insert Position
// URL: https://leetcode.com/problems/search-insert-position/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int searchInsert(int[] nums, int target) {
     int left=0;
     int right=nums.length-1;
     while(left<=right){
        int mid=left+(right-left)/2;
        if(nums[mid]==target){
            return mid;
        }
        else if(nums[mid]>target){
            right=mid-1;
        }
        else{
            left=mid+1;
        }
     }
     return left;
    }
}