// LeetCode: Replace Elements in an Array
// URL: https://leetcode.com/problems/replace-elements-in-an-array/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int j=0;j<operations.length;j++){
            int new1=operations[j][1];
            int old1=operations[j][0];
            int index=map.get(old1);
            nums[index]=new1;
            map.remove(old1);
            map.put(new1,index);
        }
        return nums;
    }
}