class Solution {
    public long subArrayRanges(int[] nums) {
        return sumSubarrayMax(nums) - sumSubarrayMin(nums);
    }

    public long sumSubarrayMin(int[] arr){
        long sum = 0;
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        int[] pse = new int[n];
        int[] nse = new int[n];
        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }

            pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        for(int i = n - 1; i >= 0; i--){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }

            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        for(int i = 0; i < n; i++){
            long left = i - pse[i];
            long right = nse[i] - i;
            sum += (long) arr[i] * left * right;
        }

        return sum;
    }

    public long sumSubarrayMax(int[] arr){
        long sum = 0;
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        int[] pge = new int[n];
        int[] nge = new int[n];
        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && arr[st.peek()] <= arr[i]){
                st.pop();
            }

            pge[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        for(int i = n - 1; i >= 0; i--){
            while(!st.isEmpty() && arr[st.peek()] < arr[i]){
                st.pop();
            }

            nge[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        for(int i = 0; i < n; i++){
            long left = i - pge[i];
            long right = nge[i] - i;
            sum += (long) arr[i] * left * right;
        }

        return sum;
    }

}