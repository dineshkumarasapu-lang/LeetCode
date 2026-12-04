// LeetCode: Set Mismatch
// URL: https://leetcode.com/problems/set-mismatch/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] findErrorNums(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        int dup=-1;
        for(int i=0;i<nums.length;i++){
            if(!hs.contains(nums[i])){
                hs.add(nums[i]);
            }else{
                dup=nums[i];
            }
        }
        int miss=-1;
        for(int i=1;i<=nums.length;i++){
            if(!hs.contains(i)){
                miss=i;
            }
        }
        return new int[]{dup,miss};
    }
}