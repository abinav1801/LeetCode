class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int high = max(nums);
        int smallest = Integer.MAX_VALUE;

        while(low <= high){
            int middle = low + (high - low) / 2;
            int sum = divisorSum(nums, middle);
            if(sum > threshold){
                low = middle + 1;
            } else {
                smallest = Math.min(smallest , middle);
                high = middle - 1;
            }
        }
        return smallest;
    }

    public int divisorSum(int[] nums, int divisor){
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum += (nums[i] + divisor - 1) / divisor;
        }
        return sum;
    }

    public int max(int[] nums){
        int maxValue = 0;
        for(int num : nums){
            maxValue = Math.max(maxValue, num);
        }
        return maxValue;
    }
}