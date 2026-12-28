class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        Stack<Character> st = new Stack<>();
        int n = seq.length();
        int[] ans = new int[n];

        for(int i = 0; i < n; i++){
            char ch = seq.charAt(i);

            if(ch == '('){
                ans[i] = st.size() % 2;
                st.push(ch);
            } else {
                st.pop();
                ans[i] = st.size() % 2;
            }
        }
        return ans;
    }
}