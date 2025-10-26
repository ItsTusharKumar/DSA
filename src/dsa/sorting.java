package dsa;

public class sorting {

    static void bubbleSort(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {
                if (arr[j] > arr[j+1]) {
                    int swap = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = swap;
                }
            }
        }
    }

    static void selectionSort(int[] arr){
        int n = arr.length;
        for(int i =0; i < n-1; i++){
            int min_index = i;
            for(int j = i+1; j < n; j++){
                if (arr[min_index] > arr[j]){
                    min_index = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = temp;
        }
    }

    static void insertionSorting(int[] arr){
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int j = i;

            while(j > 0 && arr[j] < arr[j-1]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
            }
        }
    }

    public static void main(String[] args) {
        int[] n = {2,3,6,8,4,5};
//        bubbleSort(n);
//        for(int f: n){
//            System.out.print(f+" ");
//        }
//        selectionSort(n);
        insertionSorting(n);
        for( int val : n){
            System.out.print(val + " ");
        }
//        for (int i = 0; i < n.length; i++) {
//            System.out.print(n[i]+ " ");
//        }
    }
}
