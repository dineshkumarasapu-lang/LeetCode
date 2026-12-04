// LeetCode: Mirror Distance of an Integer
// URL: https://leetcode.com/problems/mirror-distance-of-an-integer/
// Difficulty: Easy
// Synced by CodeSync AI
import java.util.*;
class Solution {
    public int mirrorDistance(int n) {
    int z=n,rem;
    int s=0;
    while(n!=0){
    rem=n%10;
    s=s*10+rem;
    n=n/10;
    }
    if(z<s){
        return s-z;
    }
    else{
        return z-s;
    }
    }
}