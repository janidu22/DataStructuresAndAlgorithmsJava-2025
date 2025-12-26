package Sorting;

public class BubbleSortAlgo {
    public static void main(String[] args) {
        int arr[] = {3,6,2,1,5};

        System.out.println("Before Sorting");
        for(int num:arr){
            System.out.print(num + " ");
        }

        // Bubble Sorting Part

        for(int i = 0; i<arr.length; i++ ){
            for(int j = 0; j<arr.length - 1 ; j++){
                if(arr[j] > arr[j + 1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        System.out.println("\nAfter Sorting by Bubble Sort");
        for(int num:arr){
            System.out.print(num + " ");
        }
    }
}
