// LeetCode: Intersection of Two Arrays
// URL: https://leetcode.com/problems/intersection-of-two-arrays/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map1=new HashMap<>();
        int count=0;
        int x=0;
        for(int i=0;i<nums1.length;i++){
                map1.put(nums1[i],1);
        }
        HashMap<Integer,Integer> map2=new HashMap<>();
        for(int i=0;i<nums2.length;i++){
           if(map1.containsKey(nums2[i])){
              map2.put(nums2[i],1);
           }
        }
        int[] a=new int[map2.size()];
         for(int num : map2.keySet()) {
            a[x++] = num;
        }
        return a;
    }
}