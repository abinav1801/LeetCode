class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        char[] str = s.toCharArray();
        for(char ch : str){
            if(ch == '(' || ch == '[' || ch == '{'){
                st.push(ch);
            } else if(ch == ')' || ch == ']' || ch == '}'){
                if(st.isEmpty()){
                    return false;
                }
                char peek = st.peek();
                if((peek == '(' && ch == ')') ||
                (peek == '[' && ch == ']') ||
                (peek == '{' && ch == '}')){
                    st.pop();
                } else {
                    return false;
                }
            }
        }

        return st.isEmpty();
    }
}