// LeetCode: Reverse Prefix of Word
// URL: https://leetcode.com/problems/reverse-prefix-of-word/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public String reversePrefix(String word, char ch) {
        int s=-1;
        String q="";
        for(int i=0;i<word.length();i++){
            if(word.charAt(i)==ch){
                s=i;
        for(int j=s;j>=0;j--){
            q=q+word.charAt(j);
        }
        for(int k=s+1;k<word.length();k++){
            q=q+word.charAt(k);
        }
        return q;
        }
        }
       return word;
    }
}