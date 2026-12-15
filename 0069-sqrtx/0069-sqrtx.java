class Solution {
    public int mySqrt(int n) {
        int low = 0;
        int high = n / 2;
        int ans = 0;
        if(n == 0) return 0;
        if(n < 4) return 1;
        while(low <= high){
            int middle = low + (high - low) / 2;
            //long sqr = middle * middle;
            if(middle == 0){
                return 0;
            }
            if(middle > n / middle){
                high = middle - 1;
            } else {
                ans = middle;
                low = middle + 1;
            }
        }
        return ans;
    }
}