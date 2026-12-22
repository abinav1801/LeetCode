class Solution {
    public int minEatingSpeed(int[] arr, int h) {
        int low = 1;
        int high = maxElement(arr);
        int ans = Integer.MAX_VALUE;
        while(low <= high){
            int middle = low + (high - low) / 2;
            long hours = minHours(arr, middle);
            if(hours > h){
                low = middle + 1;
            } else {
                ans = Math.min(ans, middle);
                high = middle - 1;
            }
        }
        return ans;
    }

    public int maxElement(int[] arrs){
        int maxValue = 0;
        for(int arr : arrs){
            maxValue = Math.max(maxValue, arr);
        }
        return maxValue;
    }

    public long minHours(int[] arr, int divisor){
        long sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum += (long)((arr[i] + divisor - 1) / divisor);
        }
        return sum;
    }
}