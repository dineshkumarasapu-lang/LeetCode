// LeetCode: Convert the Temperature
// URL: https://leetcode.com/problems/convert-the-temperature/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public double[] convertTemperature(double celsius) {

        double[] numbers = new double[2];

        numbers[0] = celsius + 273.15;
        numbers[1] = celsius * 1.80 + 32.00;

        return numbers;
    }
}