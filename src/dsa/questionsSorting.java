package dsa;

public class questionsSorting {
    static void bubbleSort(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-i-1; j++) {
                if (arr[j] == 0) { //&&arr[j+1] != 0
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

//    static void sortFruits(String[] fruits){
//        int n = fruits.length;;
//        for (int i = 0; i < n-1; i++) {
//            int min_index = i;
//            for (int j = i+1; j < n; j++) {
//                if (fruits[j].compareTo(fruits[min_index])) {
//
//                }
//            }
//        }
//    }

    public static void main(String[] args) {
        int[] a = {0,1,10,5,0,4};
        bubbleSort(a);
        for( int va : a) {
            System.out.print(va + " ");
        }
    }
}
