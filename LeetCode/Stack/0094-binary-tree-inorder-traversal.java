// LeetCode: Binary Tree Inorder Traversal
// URL: https://leetcode.com/problems/binary-tree-inorder-traversal/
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
    public List<Integer> inorderTraversal(TreeNode root) {
        ArrayList<Integer> arr=new ArrayList<>();
        if(root!=null){
            arr.addAll(inorderTraversal(root.left));
            arr.add(root.val);
            arr.addAll(inorderTraversal(root.right));
        }
        return arr;
    }
}