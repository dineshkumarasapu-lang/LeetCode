// LeetCode: Transform Array by Parity
// URL: https://leetcode.com/problems/transform-array-by-parity/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] transformArray(int[] nums) {
        int[] a=new int[nums.length];
        int s=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                a[s++]=0;
            }else{
                a[s++]=1;
            }
        }
    for(int j=0;j<nums.length-1;j++){
        for(int k=j+1;k<nums.length;k++){
            if(a[k]<a[j]){
                int temp=a[j];
                a[j]=a[k];
                a[k]=temp;
            }
        }
    }
        return a;
    }
}