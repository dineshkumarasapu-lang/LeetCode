// LeetCode: Kth Largest Element in an Array
// URL: https://leetcode.com/problems/kth-largest-element-in-an-array/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> p=new PriorityQueue<>();
        for(int i=0;i<nums.length;i++){
            p.add(nums[i]);
        }
        for(int j=1;j<nums.length-k+1;j++){
            p.poll();
        }
        return p.peek();
    }
}