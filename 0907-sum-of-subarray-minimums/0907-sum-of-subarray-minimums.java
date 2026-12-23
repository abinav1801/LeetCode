class Solution {
    public int sumSubarrayMins(int[] arr) {
        long sum = 0;
        int mod = 1000000007;
        int n = arr.length;

        int[] pse = new int[n];
        int[] nge = new int[n];

        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < n; i++) {

            while(!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            pse[i] = st.isEmpty() ? -1 : st.peek();

            st.push(i);
        }

        st.clear();

        // Step 2: Next Smaller or Equal Element
        for(int i = n - 1; i >= 0; i--) {

            while(!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }

            nge[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }


        for(int i = 0; i < n;i++){
            long left = i - pse[i];
            long right = nge[i] - i;

            long contribution = (long) arr[i] * left * right;

            sum = (sum + contribution) % mod;
        }

        return (int)sum;
    }
}