// LeetCode: Majority Element
// URL: https://leetcode.com/problems/majority-element/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int majorityElement(int[] nums) {
HashMap<Integer,Integer> dic=new HashMap<>();
        int count=0;
        int n=nums.length/2;
        for(int i=0;i<nums.length;i++){
            int key=nums[i];
            if(dic.containsKey(key)){
                int v=dic.get(key);
                dic.put(key,v+1);
            }else{
                dic.put(key,1);
            }
        }
        for(int key:dic.keySet()){
            int v=dic.get(key);
            if(v>n){
                return key;
            }
        }
        return -1;
    }
}