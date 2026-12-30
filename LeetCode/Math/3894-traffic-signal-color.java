// LeetCode: Traffic Signal Color
// URL: https://leetcode.com/problems/traffic-signal-color/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public String trafficSignal(int timer) {
        if(timer==0){
            return "Green";
        }else if(timer==30){
            return "Orange";
        }else if(30<timer && timer<=90){
            return "Red";
        }
        else{
            return "Invalid";
        }
    }
}