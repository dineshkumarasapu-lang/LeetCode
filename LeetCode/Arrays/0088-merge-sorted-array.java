// LeetCode: Merge Sorted Array
// URL: https://leetcode.com/problems/merge-sorted-array/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int arr[]=new int[m+n];
        int x=0;
        int y=0;
        int z=0;
        while(x<m && y<n){
            if(nums1[x]<nums2[y]){
                arr[z]=nums1[x];
                z++;
                x++;
            }else{
                arr[z]=nums2[y];
                z++;
                y++;
            }
        }
        while(x<m){
            arr[z]=nums1[x];
                z++;
                x++;
        }
        while(y<n){
            arr[z]=nums2[y];
                z++;
                y++;
        }
        for(int i=0;i<m+n;i++){
            nums1[i]=arr[i];
        }
    }
}