// LeetCode: Kids With the Greatest Number of Candies
// URL: https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> ans = new ArrayList<>();
        int s=0;
        int max=0;
        for(int j=0;j<candies.length;j++){
            if(candies[j]>max){
                max=candies[j];
            }
        }
        for(int i=0;i<candies.length;i++){
            candies[i]+=extraCandies;
            if(candies[i]>=max){
                ans.add(true);
            }
            else{
                ans.add(false);
            }
        }
        return ans;
    }
}