// LeetCode: Palindrome Linked List
// URL: https://leetcode.com/problems/palindrome-linked-list/
// Difficulty: Easy
// Synced by CodeSync AI
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        ArrayList<Integer> a=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            a.add(temp.val);
            temp=temp.next;
        }
        int left=0;
        int right=a.size()-1;
        while(left<right){
            if(a.get(left)!=a.get(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}