// LeetCode: Reverse String Prefix
// URL: https://leetcode.com/problems/reverse-string-prefix/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public String reversePrefix(String s, int k) {
        String a="";
        for(int i=k-1;i>=0;i--){
            a=a+s.charAt(i);
        }
        for(int j=k;j<s.length();j++){
            a=a+s.charAt(j);
        }
        return a;
    }
}