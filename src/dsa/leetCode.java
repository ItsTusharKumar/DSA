package dsa;

import java.util.Scanner;

public class leetCode {
    static void mergeLand(int[] arr){
//        int sum = Integer.MIN_VALUE;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] > sum ) {
//                sum = arr[i];
//            }
//        }
        int swap = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    swap = arr[i];
                    arr[i] = arr[j];
                    arr[j] = arr[i];
                }
            }
        }

    }
    static void printArray(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
        System.out.println(" ");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {10, 9 , 8, 7, 3, 11};
        mergeLand(arr);
        printArray(arr);
    }
}
