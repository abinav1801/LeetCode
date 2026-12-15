class Solution {
    public int mySqrt(int n) {
        if (n == 0 || n == 1) return n;

        int low = 1;
        int high = n / 2;

        while (low <= high) {
            int middle = low + (high - low) / 2;

            long sqr = (long) middle * middle;

            if (sqr == n) {
                return middle;
            } 
            else if (sqr > n) {
                high = middle - 1;
            } 
            else {
                low = middle + 1;
            }
        }

        return high;
    }
}