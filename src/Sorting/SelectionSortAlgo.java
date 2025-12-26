package Sorting;

public class SelectionSortAlgo {
    public static void main(String[] args) {
        int arr[] = {3,6,2,1,5};

        System.out.println("Before Sorting");
        for(int num:arr){
            System.out.print(num + " ");
        }

        // selection Sort part
        for(int i = 0; i < arr.length -1 ; i++){
            int min = i;
            for(int j = i + 1; j < arr.length; j++){
                if(arr[min] > arr[j]){
                    min = j;
                }
            }

            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }

        System.out.println("\nAfter Sorting by Selection Sort");
        for(int num:arr){
            System.out.print(num + " ");
        }
    }
}
