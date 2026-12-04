// LeetCode: Fibonacci Number
// URL: https://leetcode.com/problems/fibonacci-number/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int fib(int n) {
        int a=0;
        int b=1;
        int c=0;
    while(n > 0) {
    c = a + b;
    a = b;
    b = c;
    n--;
}
  return a;
    }
}