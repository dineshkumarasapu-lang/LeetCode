// LeetCode: Kth Distinct String in an Array
// URL: https://leetcode.com/problems/kth-distinct-string-in-an-array/
// Difficulty: Easy
// Synced by CodeSync AI
import java.util.*;

class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        for(int i = 0; i < arr.length; i++) {

            String ch = arr[i];

            if(!map.containsKey(ch)) {
                map.put(ch, 1);
            } else {
                int s = map.get(ch);
                map.put(ch, s + 1);
            }
        }

        for(int i = 0; i < arr.length; i++) {
            if(map.get(arr[i]) == 1) {
                k--;
                if(k == 0) {
                    return arr[i];
                }
            }
        }
        return "";
    }
}