// LeetCode: Maximum Product of Two Digits
// URL: https://leetcode.com/problems/maximum-product-of-two-digits/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int maxProduct(int n) {
        int num = String.valueOf(n).length();
        int[] s = new int[num];

        int i = 0;
        while (n > 0) {
            int r = n % 10;
            s[i++] = r;
            n = n / 10;  
        }

        int a = Integer.MIN_VALUE;
        int l = 0;
        int d;
        int r = s.length - 1;

        while (l < r) {
            d = s[l] * s[r];
            a = Math.max(a, d);

            if (s[l] < s[r]) {
                l++;
            } else {
                r--;
            }
        }

        return a;
    }
}