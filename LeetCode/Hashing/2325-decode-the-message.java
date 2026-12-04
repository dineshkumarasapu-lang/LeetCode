// LeetCode: Decode the Message
// URL: https://leetcode.com/problems/decode-the-message/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
public String decodeMessage(String key, String message) {
  HashMap<Character,Character> hm = new HashMap<>();
int temp = 97;
for (int i = 0; i < key.length(); i++) {
    char ch = key.charAt(i);
    if (ch != ' ' && !hm.containsKey(ch)) {
        hm.put(ch, (char) temp);
        temp++;
    }
}

String ans = "";

for (int j = 0; j < message.length(); j++) {
    char c = message.charAt(j);
    if (c != ' ') {
        ans += hm.get(c);
    } else {
        ans += ' ';
    }
}
return ans;
    }
}