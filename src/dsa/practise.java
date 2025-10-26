package dsa;

import java.util.Scanner;

public class practise {
//    static int countMe() {
//        System.out.print("Please Enter a Number: ");
//        Scanner sc = new Scanner(System.in);
//        int num = sc.nextInt();
//        int r = 0;
//        for (int i = 1; i < num+1; i++) {
//            r = i;
//            System.out.print(i);
//        }
//            return r;
//    }

//    static int addShit() {
//        System.out.println("Please enter the first digit: ");
//        Scanner sc = new Scanner(System.in);
//        int first = sc.nextInt();
//        System.out.println("Please enter the second digit: ");
//        Scanner scc = new Scanner(System.in);
//        int second = scc.nextInt();
//        int togth = 0;
//        if (first < second) {
//            for (int i = first; i < second + 1; i++) {
//                togth += i;
//
//            }
//            System.out.print(togth);
//        } else if (first > second) {
//            for (int i = first; i < second + 1; i--) {
//                togth += i;
//
//            }
//            System.out.print(togth);
//        } else {
//            System.out.println("Enter Again");
//        }
//    return togth;
//    }

    public static void main(String[] args) {
        //count the number
//        countMe();

//        addShit();
        System.out.println("Enter the first no. : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Enter the columns no. : ");
        int k = sc.nextInt();
        int digiSum = 0;
        int original = n;
//      to get the sum of digits
//        while (n > 0) {
//            digiSum += n % 10 ;
//            n = n / 10;
//        }
//        System.out.println("Your answer of the digits "+original+" is "+digiSum);
//      reverse of digit
//        while (n > 0) {
//            digiSum = n % 10;
//            n = n / 10;
//            System.out.print(digiSum);
//        }
        // add odd sub even
//        int ans = 0;
//        for (int i = 1; i <= n; i++) {
//            if (i % 2 == 0) {
//                ans -= i;
//            } else{
//                ans += i;
//            }
//
//        }
//        System.out.println(ans);
//        int fac = 1;
//        for (int i = 1; i <= n; i++) {
//            fac = fac * i;
//        }
//
//        System.out.println(fac);
//        for printing * in matrix
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= k; j++) {
//                System.out.print("*");
//
//            }
//            System.out.println();
//        }

            //for printing hollow rectangular pattern
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= k; j++) {
//                if (i == 1 || i == n || j == 1 || j == k) {
//                    System.out.print("*");
//                }else {
//                    System.out.print(" ");
//                }
//            }
//            System.out.println();
//        }
        //print in triangular shape

//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print("*");
//            }
//            System.out.println();

//        }

        //inverse triangle
//        for (int i = n; i >= 1; i--) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print("*");
//
//            }
//
//            System.out.println();
//        }
//      print pyramid
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n-1; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2*i-1; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

    }
}
