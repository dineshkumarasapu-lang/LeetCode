// LeetCode: Pascal's Triangle
// URL: https://leetcode.com/problems/pascals-triangle/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> li = new ArrayList<>();

        ArrayList<Integer> firstRow = new ArrayList<>();
        firstRow.add(1);
        li.add(firstRow);

        for (int i = 1; i < numRows; i++) {

            ArrayList<Integer> ans = new ArrayList<>();
            ans.add(1);

            for (int j = 1; j < i; j++) {
                ans.add(li.get(i - 1).get(j - 1)
                      + li.get(i - 1).get(j));
            }

            ans.add(1);
            li.add(ans);
        }

        return li;
    }
}