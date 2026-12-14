class Solution {
    public int findMin(int[] arr) {
        int low = 0;
        int high = arr.length - 1;

        while(low < high){
            int middle = low + (high - low) / 2;

            if(arr[middle] > arr[high]){
                low = middle + 1;
            } else {
                high = middle;
            }
        }

        return arr[low];
    }
}