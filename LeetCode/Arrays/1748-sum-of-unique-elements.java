// LeetCode: Sum of Unique Elements
// URL: https://leetcode.com/problems/sum-of-unique-elements/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int sumOfUnique(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int sum=0;
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                int prev=map.get(nums[i]);
                map.put(nums[i],prev+1);
            }
            else{
                map.put(nums[i],1);
            }
        }
        for(Integer key:map.keySet()){
            if(map.get(key)==1){
                sum+=key;
            }
        }
        return sum;
    }
}