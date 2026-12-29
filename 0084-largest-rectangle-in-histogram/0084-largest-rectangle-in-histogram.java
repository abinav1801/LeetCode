class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int maxLen = 0;
        int n = heights.length;

        for(int i = 0; i <= n; i++){
            int curr = (i == n) ? 0 : heights[i];
            while(!st.isEmpty() && heights[st.peek()] > curr){
                int height = heights[st.pop()];
                int nse = i;
                int pse = st.isEmpty() ? -1 : st.peek();
                int width = nse - pse - 1;
                int area = width * height;
                maxLen = Math.max(maxLen, area);
            }

            st.push(i);
        }
        return maxLen;
    }
}