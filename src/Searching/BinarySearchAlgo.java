package Searching;

public class BinarySearchAlgo {
    public static void main(String[] args) {

        // u can only use binary in sorted arrays or else use linear if the data set is small

        int arr[] =  {1,3,4,5,6,7,9,10};
        int target = 6;

        int result = SearchByBinary(arr,target);

        if(result != -1){
            System.out.println("Element found at index:  " + result);
        }else {
            System.out.println("Element not found");
        }
    }

    private static int SearchByBinary(int[] arr, int target) {
        int low = 0;
        int high = arr.length-1;

        while(low <= high){
            int mid = low + (high-low)/2;
            if(arr[mid] == target){
                return mid;
            }else if(arr[mid] < target){
                low = mid+1;
            }else {
                high = mid - 1;
            }
        }

        return -1;
    }
}
