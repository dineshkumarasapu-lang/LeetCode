// LeetCode: Find Minimum Operations to Make All Elements Divisible by Three
// URL: https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/
// Difficulty: Easy
// Synced by CodeSync AI
import java.util.*;
class Solution {
    public int minimumOperations(int[] nums) {
        int count=0;
        int s=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%3==0){
                count=count;
            }
            else{
                if(nums[i]%3>1){
                    count++;
                }else{
                    s++;
                    }
            }
        }
    return count+s;   
    }
}