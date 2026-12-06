// LeetCode: Find First Palindromic String in the Array
// URL: https://leetcode.com/problems/find-first-palindromic-string-in-the-array/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public String firstPalindrome(String[] words) {
        for(int i=0;i<words.length;i++){
            String n=words[i];
            boolean flag=true;
            int left=0;
            int right=n.length()-1;
            while(left<right){
                if(n.charAt(left)!=n.charAt(right)){
                    flag=false;
                    break;
                }
                left++;
                right--;
            }
            if(flag){
                return n;
            }
        }
        return "";
    }
}