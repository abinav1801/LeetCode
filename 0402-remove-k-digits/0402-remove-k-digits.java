class Solution {
    public String removeKdigits(String nums, int k) {
        Stack<Character> st = new Stack<>();
        for(char num : nums.toCharArray()){
            while(!st.isEmpty() && k > 0 && st.peek() > num){
                st.pop();
                k--;
            }

            st.push(num);
        }

        while(k > 0){
            st.pop();
            k--;
        }

        StringBuilder sb = new StringBuilder();
        for(char num : st){
            sb.append(num);
        }

        int i = 0;
        while(i < sb.length() && sb.charAt(i) == '0'){
            i++;
        }

        String result = sb.substring(i);

        return result.isEmpty() ? "0" : result;
    }
}