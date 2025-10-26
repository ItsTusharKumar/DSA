package dsa;

import java.util.Scanner;

public class arrayTwoPointer {
    static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            System.out.print(" ");
        }
    }
    static void basicShift(int[] arr) {
        int zero = 0;
        int one = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                zero++;
            } else {
                one++;
            }
        }
        for (int i = 0; i < zero; i++) {
            arr[i] = 0;
        }
        for (int i = zero+1; i < arr.length; i++) {
            arr[i] = 1;
        }
    }
    static void pointerShift(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            // Move left forward if it's already 0
            while (left < right && arr[left] == 0) {
                left++;
            }

            // Move right backward if it's already 1
            while (left < right && arr[right] == 1) {
                right--;
            }

            // Swap if left is 1 and right is 0
            if (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }
    }
    static void evenOddArray(int[] arr) {
        int left = 0;
        int right = arr.length-1;
        while (left < right) {
            while (left < right && arr[left] % 2 == 0) {
                left++;
            }
            while (left < right && arr[right] % 2 == 1){
                right--;
            }
            if(arr[left] % 2 > arr[right] % 2){
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }
    }
    static void squareArrange(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] * arr[i];
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
                else {
                    j++;
                }
            }
        }
    }
    static int[] prefixFix(int[] arr){
        int n = arr.length;
        int[] pref = new int[n];
        pref[0] = arr[0];
        for (int i = 1; i < n; i++) {
            pref[i] = pref[i-1] + arr[i];
        }
        return pref;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        int x = sc.nextInt();
        int[] arr = new int[x];
        System.out.println("Enter the element of array: ");
        for (int i = 0; i < x; i++) {
            arr[i] = sc.nextInt();
        }
//        basicShift(arr);
//        pointerShift(arr);
//        evenOddArray(arr);
//        squareArrange(arr);
        int[] pref = prefixFix(arr);
        printArray(pref);
    }
}
