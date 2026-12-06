// LeetCode: Restore Finishing Order
// URL: https://leetcode.com/problems/restore-finishing-order/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        int[] ans=new int[friends.length];
        int s=0;
        for(int i=0;i<order.length;i++){
         for(int j=0;j<friends.length;j++){
             if(order[i]==friends[j]){
                 ans[s++]=friends[j];
             }
         }
        }
        return ans;
    }
}