// LeetCode: Median of Two Sorted Arrays
// URL: https://leetcode.com/problems/median-of-two-sorted-arrays/
// Difficulty: Hard
// Synced by CodeSync AI
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
    int n=nums1.length;
     int m=nums2.length;
    int[] a=new int[n+m];
        int k=0,c,b;
        double mid;
    for(int i=0;i<n;i++){
        a[k++]=nums1[i];
    }
    for(int j=0;j<m;j++){
        a[k++]=nums2[j];
        }
    Arrays.sort(a);
        if((n+m)%2!=0){
            mid=a[(n+m)/2];
        }
        else{
            c=a[(n+m)/2];
            b=a[(n+m)/2-1];
            mid=(double)(c+b)/2;
        }
        return mid;
    }
}