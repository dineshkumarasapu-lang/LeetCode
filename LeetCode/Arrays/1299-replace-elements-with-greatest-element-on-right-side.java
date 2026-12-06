// LeetCode: Replace Elements with Greatest Element on Right Side
// URL: https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] replaceElements(int[] arr) {
        int m=arr.length;
        int[] s=new int[m];
        int a=0;
        for(int i=0;i<m-1;i++){
            int max=Integer.MIN_VALUE;
            for(int j=i+1;j<m;j++){
                if(arr[j]>max){
                    max=arr[j];
                    
                }
            }
            s[a++]=max;
        }
        s[a++]=-1;
        return s;
    }
}