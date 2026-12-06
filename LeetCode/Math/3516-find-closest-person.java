// LeetCode: Find Closest Person
// URL: https://leetcode.com/problems/find-closest-person/
// Difficulty: Easy
// Synced by CodeSync AI
import java.util.*;
class Solution {
    public int findClosest(int x, int y, int z) {
        if(Math.abs(x-z)<Math.abs(y-z)){
            return 1;
        }else if(Math.abs(x-z)>Math.abs(y-z)){
            return 2;
        }
        return 0;
        }
    }