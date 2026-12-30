// LeetCode: Third Maximum Number
// URL: https://leetcode.com/problems/third-maximum-number/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int thirdMax(int[] a) {

        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;

        for (int i = 0; i < a.length; i++) {

            if (a[i] > first) {
                third = second;
                second = first;
                first = a[i];
            }
            else if (a[i] < first && a[i] > second) {
                third = second;
                second = a[i];
            }
            else if (a[i] < second && a[i] > third) {
                third = a[i];
            }
        }

        if (third != Long.MIN_VALUE) {
            return (int) third;
        } else {
            return (int) first;
        }
    }
}