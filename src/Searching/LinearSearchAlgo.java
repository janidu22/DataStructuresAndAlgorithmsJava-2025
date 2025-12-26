package Searching;

public class LinearSearchAlgo {

    public static void main(String[] args) {
        int arr[] =  {1,5,3,4,2,7,9,6};
        int target = 9;

        int result =  SearchByLinear(arr,target);

        if(result != -1){
            System.out.println("Element found at index: " + result);
        }else {
            System.out.println("Element not found");
        }
    }

    private static int SearchByLinear(int[] arr, int target) {
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }

}
