// LeetCode: Baseball Game
// URL: https://leetcode.com/problems/baseball-game/
// Difficulty: Easy
// Synced by CodeSync AI
class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st=new Stack<>();
        int a=0;
        for(int i=0;i<operations.length;i++){
            String ch=operations[i];
            if(ch.equals("+")){
                int to=st.pop();
                int to2=st.peek();
                int ans=to+to2;
                st.push(to);
                st.push(ans);
            }else if(ch.equals("D")){
                int to=st.peek();
                st.push(to*2);
            }else if(ch.equals("C")){
                st.pop();
            }else{
                st.push(Integer.valueOf(ch));
            }
        }
        for(int i:st){
            a+=i;
        }
        return a;
    }
}