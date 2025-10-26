package dsa;

import java.util.Scanner;

public class recursion {
    static void printDecreasing(int n) {
        if (n == 1) {
            System.out.println(1);
            return;
        }
        System.out.println(n);
        printDecreasing(n-1);
    }
    static int factorial(int n) {
        if (n == 1) return 1;

        return n * factorial(n-1);
    }

    static int fibonacci(int n){
        if (n == 0) return 0;
        if ( n == 1) return 1;
         return fibonacci(n-1) + fibonacci(n-2);
    }
    static int sumDigit(int n) {
        if( n <= 9) return 1;

        int sum = sumDigit(n/10);
        return sum + n%10 ;

    }
    static int countMe(int n){
        if (n <= 9) {
            return 1;
        }
        return countMe(n%10) +1;
    }
    static int powerSum(int p, int q){
        if (q == 0) return 1;
        return powerSum(p,q-1)*p;
    }
    static void kmul(int k, int num){
        if (k == 1) {
            System.out.println(num);
            return;
        }
        kmul(k-1,num);
        System.out.println(num * k);
    }
    static int seriesSum(int n){
        if (n == 0) return 0;

        if (n%2 == 0) {
            return seriesSum(n-1) - n;
        } else {
            return seriesSum(n-1) + n;
        }
    }
    static void gcdSimple(int x, int y){
        int min = Math.min(x,y);
//        System.out.println(min);
        if (min == 1 || min == 0) {
            return ;
        }
//        System.out.println("i am runnung");
        for (int i = min; i > 0; i--) {
            if (x % i == 0 && y % i == 0) {
                System.out.println(i);
                return;
            }
            if (x % i != 0 && y % i != 0) {
                System.out.println("1");
            }
        }
    }
    static int igcd(int x, int y){
        while (x % y != 0) {
            int rem = x % y;
            x = y;
            y = rem;
        }
        return y;
    }
    static int euclidGcd(int x, int y){
        if (x == 0) return y;
        if (y == 0) return x;
         return euclidGcd(y, x%y);
    }
    static void printArray(int[] arr, int n){
        if(n == arr.length){
            return;
        }
        System.out.println(arr[n]);
        printArray(arr,n+1);
    }
    static int maxArray(int[] arr, int x){
        if (x == arr.length) {
            return 0;
        }
//        if(temp < arr[x]) {
//            temp = arr[x];
//        }
        int maxMe = maxArray(arr,x+1);
        return  Math.max(arr[x],maxMe);
    }
    static int sumArray(int[] arr, int n){
        if(n == arr.length) return 0;
        int sum = sumArray(arr,n+1);
        return arr[n]+sum;
    }
    static void targetArray(int[] arr, int x, int y){
        if (y == arr.length) {
            return;
        }
        if(x != arr[y]) {
            targetArray(arr,x,y+1);
        } else {
            System.out.println("True: "+x+" Exists");
        }
    }
    // program to get indexes of the target digit from array and print that
    static int repeatIndex(int[] arr, int x, int target, int z){
        if (z == arr.length) {
            return 0;
        }
        if(arr[z] == target) {
            System.out.println(z);
        }
        return repeatIndex(arr,x,target,z+1);
    }
    
//    static boolean targetArray(int[] arr, int x, int target, int z){
//        if (z == arr.length) {
//            return false;
//        }
//        if(arr[z] == target) return true;
//        return targetArray(arr,x,target,z+1);
//    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the index no.");
        int n = sc.nextInt();
        System.out.println("Target number: ");
        int y = sc.nextInt();
//        System.out.println(euclidGcd(n,y));
        int[] arr = {3,4,5,6,7,1,7,8,9,7};
        repeatIndex(arr,arr.length,7,0);
//        targetArray(arr,y,n);
//        targetArray(arr,arr.length,7,0);
//        if(targetArray(arr,arr.length,7,0)){
//            System.out.println("Found");
//        } else {
//            System.out.println("Not Found");
//        }
//        System.out.println(sumArray(arr, n));
//        System.out.println(maxArray(arr,n));
//        printArray(arr,n);
//        System.out.println(igcd(n,y));
//        gcdSimple(n,y);
//        printDecreasing(n);
//        System.out.println(factorial(n));
//        System.out.println(fibonacci(n));
//        System.out.println(sumDigit(n));
//        System.out.println(countMe(n));
//        System.out.println(powerSum(2,3));
//        kmul(5,12);
//        System.out.println(seriesSum(n));
    }
}
