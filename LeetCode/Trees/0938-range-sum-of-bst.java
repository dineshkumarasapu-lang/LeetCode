// LeetCode: Range Sum of BST
// URL: https://leetcode.com/problems/range-sum-of-bst/
// Difficulty: Easy
// Synced by CodeSync AI
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int rangeSumBST(TreeNode root, int low, int right) {
        if (root == null) {
            return 0;
        }
        int s=0;
        if(root.val>=low && root.val<=right){
            s=s+root.val;
        }
        if(root.val>low){
            s+=rangeSumBST(root.left,low,right);
        }
        if(root.val<right){
            s+=rangeSumBST(root.right,low,right);
        }
        return s;
    }
}