class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Character> st = new Stack<>();
        char[] str = s.toCharArray();

        for(char ch : str){
            if(ch == '('){
                st.push(ch);
            } else {
                if(!st.isEmpty() && (ch == ')' && st.peek() == '(')){
                    st.pop();
                } else {
                    st.push(ch);
                }
            }
        }
        return st.size();
    }
}