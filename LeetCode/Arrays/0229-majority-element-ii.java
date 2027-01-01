// LeetCode: Majority Element II
// URL: https://leetcode.com/problems/majority-element-ii/
// Difficulty: Medium
// Synced by CodeSync AI
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> a=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i],1);
            }
            else{
                int pre=map.get(nums[i]);
                map.put(nums[i],pre+1);
            }
        }
        for(int key:map.keySet()){
            if(map.get(key)>nums.length/3){
                a.add(key);
            }
        }
        return a;
    }
}