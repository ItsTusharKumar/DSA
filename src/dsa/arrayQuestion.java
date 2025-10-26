package dsa;

import java.util.Scanner;

public class arrayQuestion {
    static int sumTarget(int[] arr, int x) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                if (arr[i] + arr[j] == x) {
                    sum++;
                }
            }
        }
        return sum;
    }
    static void arrayManupulator(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    arr[i] = 0;
                    arr[j] = 0;

                }

            }
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                System.out.print(arr[i]);
            }
        }
    }
    static void inputArray(int[] arr, int n){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the element in array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
    }
    static void printArray(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
    }
    static int firstLargest(int[] arr) {
        int num = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > num) {
                num = arr[i];
            }
        }
        return num;
    }
    static int secondLargest(int[] arr){
        int mx = firstLargest(arr);

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == mx) {
                arr[i] = Integer.MIN_VALUE;
            }
        }
        int secondNum = firstLargest(arr);
        return secondNum;
    }
    static int firstCommon(int[] arr){
        int first = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return arr[i];
                }
            }
        }
        return -1;
    }
    static void swapInteger(int x, int y){
        int a = x + y;
        x = a - x;
        y = a - y;
        System.out.print("Swap values are a= "+x+" b= "+y);
    }
    static void basicRev(int[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
        }
//        int i = arr.length-1, j = 0;
//        while(i >= 0){
//            arr[j++] = arr[i--];
//        }
    }
    static void swapArray(int[] arr, int x, int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }
    static void reverseArray(int[] arr, int i, int j) {

        while(i < j){
            swapArray(arr, i, j);
            i++;
            j--;
        }
    }
    static int[] rotateArray(int[] arr, int k){
        int n = arr.length;
        k = k%n;
        int[] ans = new int[n];
        int j = 0;
        for (int i = n-k; i < n; i++) {
            ans[j++] = arr[i];
        }
        for (int i = 0; i < n-k; i++) {
            ans[j++] = arr[i];
        }
        return ans;
    }
    static void rotateInPlace(int[] arr, int k){
        int n = arr.length;
        k = k %n;
        reverseArray(arr, 0, n-k-1);
        reverseArray(arr, n-k, n-1);
        reverseArray(arr, 0, n-1);
    }
    static int[] makeFrequencyArray(int[] arr){
        int[] freq = new int[100005];
        for (int i = 0; i < arr.length; i++) {
            freq[arr[i]]++;
        }
        return freq;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        inputArray(arr, n);
//        System.out.print("Enter the target no.: ");
//        int x  = sc.nextInt();
//        System.out.println(sumTarget(arr, x));
//        arrayManupulator(arr);
//        System.out.println(firstLargest(arr));
//        System.out.println(secondLargest(arr));
//        System.out.println(firstCommon(arr));
//        System.out.println("Enter the values of a and b : ");
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        swapInteger(a, b);
//        basicRev(arr);
//        reverseArray(arr);
        int[] freq = makeFrequencyArray(arr);
        System.out.println("Enter the no of queries: ");
        int k = sc.nextInt();
//        int[] ans = rotateArray(arr, k);
//        rotateInPlace(arr, k);
        while(k > 0){
            System.out.print("Enter number to be searched ");
            int x = sc.nextInt();
            if (freq[x] > 0) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
            k--;
        }
//        printArray(arr);
    }
}
