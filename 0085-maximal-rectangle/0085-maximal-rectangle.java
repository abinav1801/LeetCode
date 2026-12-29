
class Solution {
    public int maximalRectangle(char[][] matrix) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        int maxArea = 0;
        int[] heights = new int[cols];

        for(int i = 0; i < rows; i++){

            for(int j = 0; j < cols; j++){

                if(matrix[i][j] == '1'){
                    heights[j]++;
                } else {
                    heights[j] = 0;
                }
            }

            maxArea = Math.max(
                maxArea, longestRectangle(heights)
            );
        }

        return maxArea;
    }

    public int longestRectangle(int[] heights){

        Stack<Integer> st = new Stack<>();

        int maxLen = 0;
        int n = heights.length;

        for(int i = 0; i <= n; i++){

            int curr = (i == n) ? 0 : heights[i];

            while(!st.isEmpty() &&
                  heights[st.peek()] > curr){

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
