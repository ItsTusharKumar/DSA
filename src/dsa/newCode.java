package dsa;

import java.util.Scanner;

public class newCode {
    public static void main(String[] args) {
//        System.out.print("Enter the number: ");
//        Scanner sc = new Scanner(System.in);
//        int num = sc.nextInt();
//        int r = 0;
//        while (num > 0) {
//            num = num/10;
//            r++;
//        }
//        System.out.print(r);
//    }
//      sum of digit
//        System.out.println("Enter a Number: ");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int r = 0;
//        while(n > 0) {
//            r += n % 10;
//            n = n / 10 ;
//        }
//        System.out.print(r);
//     revrese digit

//        System.out.print("Enter a number: ");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int r = 0;
//        while(n > 0) {
//            r = r * 10 + n %10;
//            n = n /10;
//
//        }
//        System.out.print(r);

        //series add or sub
//        System.out.print("Enter a number: ");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int r = 0;
//        while(n > 0) {
//            int jarr = n % 10;
//            if (jarr % 2 == 0) {
//                r -= jarr;
//            } else {
//                r += jarr;
//            }
//            n = n / 10 ;
//        }
//        System.out.println(r);
//  factorial
//        System.out.print("Enter a factorial: ");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int r = 1;
//        for (int i = 1; i < n+1; i++) {
//            r = r * i ;
//        }
//        System.out.print(r);

//      rectangle
        System.out.print("Enter the no of Rows: ");
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();

        System.out.print("Enter the no of Column: ");
        int c = sc.nextInt();
//
//        if (r == 0 || c == 0) {
//            System.out.print("Enter a number above 0");
//        }
//
//        for (int i = 1; i < r+1; i++) {
//            for (int j = 1; j < c+1; j++) {
//                System.out.print("*");
//            }
//            System.out.println("");
//        }

//        for (int i = 1; i <= r; i++) {
//            for (int j = 1; j <= c; j++) {
//                if (i == 1 || i == r || j ==1 || j == c) {
//                    System.out.print("*");
//                } else {
//                    System.out.print(" ");
//                }
//            }
//            System.out.println(" ");
//        }
//      triangle
//        for (int i = 1; i <= r; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print("*");
//            }
//            System.out.println(" ");
//        }

        for (int i = r; i > 0; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }

    }
}
