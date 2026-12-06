// LeetCode: Single Number
// URL: https://leetcode.com/problems/single-number/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int singleNumber(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
               int prev=map.get(nums[i]);
               map.put(nums[i],prev+1); 
            }else{
                map.put(nums[i],1);
            }
        }
        for(int i=0;i<nums.length;i++){
        if(map.get(nums[i])==1){
            return nums[i];
        }
    }
    return -1;
    }
}