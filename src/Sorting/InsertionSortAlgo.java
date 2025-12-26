package Sorting;

import java.util.Arrays;

public class InsertionSortAlgo {

    public static void main(String[] args) {
        int arr[] = {3,6,2,1,5};

        System.out.println("Before Sorting");
        for(int num:arr){
            System.out.print(num + " ");
        }

        // Insertion Sorting Part
        for(int i = 1; i < arr.length; i++){
            int key = arr[i];
            int j = i-1;

            while (j >= 0 && arr[j] > key) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }

        System.out.println("\nAfter Sorting by Insertion Sort");
        for(int num:arr){
            System.out.print(num + " ");
        }
    }


}
