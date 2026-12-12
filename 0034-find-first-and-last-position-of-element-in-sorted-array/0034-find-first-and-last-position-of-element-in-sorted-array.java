class Solution {
    public int[] searchRange(int[] arr, int target) {
        int[] ans = {-1, -1};

        int low = 0;
        int high = arr.length - 1;

        while(low <= high){
            int middle = low + (high - low) / 2;
            if(arr[middle] == target){
                ans[0] = middle;
                high = middle - 1;
            } else if(arr[middle] > target){
                high = middle - 1;
            } else {
                low = middle + 1;
            }
        }

        low = 0;
        high = arr.length - 1;

        while(low <= high){
            int middle = low + (high - low) / 2;
            if(arr[middle] == target){
                ans[1] = middle;
                low = middle + 1;
            } else if(arr[middle] < target) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return ans;        
    }
}