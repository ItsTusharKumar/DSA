package dsa;

import java.util.Scanner;
class arrayShit{
     void printArray(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
         System.out.println(" ");
    }
}

public class intermediateArray {
//    static void printArray(int[] arr){
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i]);
//        }
//    }
    static void inputArray(int[] arr){
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }
    public static void main(String[] args) {
        arrayShit obj = new arrayShit();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter "+n+" no. of elements ");
        inputArray(arr);
        obj.printArray(arr);
//        printArray(arr);
        System.out.print("Enter the x element you want to count: ");
        int x = sc.nextInt();
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == x) {
                total = i;
            }
        }
        System.out.println(total);
    }
}
