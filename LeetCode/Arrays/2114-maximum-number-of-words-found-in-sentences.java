// LeetCode: Maximum Number of Words Found in Sentences
// URL: https://leetcode.com/problems/maximum-number-of-words-found-in-sentences/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int mostWordsFound(String[] sentence) {
        int max=0;
    for( int i=0;i<sentence.length;i++){
        String s=sentence[i];
        int count=1;
    for(int j=0;j<sentence[i].length();j++){
        if(sentence[i].charAt(j) == ' '){
            count++;
        }
    }
        if(max<count){
            max=count;
        }
    }
        return max;
    }
}