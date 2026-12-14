class Solution {
    public int singleNonDuplicate(int[] arr) {
        int low = 0;
        int high = arr.length - 1;

        while(low < high){
            int middle = low + (high - low) / 2;

            if(middle % 2 == 1){
                middle--;
            }

            if(arr[middle] == arr[middle + 1]){
                low = middle + 2;
            } else {
                high = middle;
            }
        }
        return arr[low];
    }
}