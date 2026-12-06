// LeetCode: Length of Last Word
// URL: https://leetcode.com/problems/length-of-last-word/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int lengthOfLastWord(String s) {
       s=s.trim();
       int count=0;
      
       for(int i=s.length()-1;i>=0;i--)
       {
        if(s.charAt(i)==' ')
        {
           break;
        }
        count++;
       }
       return count;
        
    }
}