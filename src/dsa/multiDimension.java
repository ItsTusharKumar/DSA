package dsa;

import java.util.Scanner;

public class multiDimension {
    static void printMatrix(int[][] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]+ " ");
            }
            System.out.println(" ");
        }
    }
    static void add(int[][] a, int r1, int c1, int[][] b, int r2, int c2){
        if (r1 != r2 || c1 != c2) {
            System.out.println("Wrong input- Addition not possible");
            return;
        }
        int[][] sum = new int[r1][c1];
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println("Sum is");
        printMatrix(sum);
    }
    static int[][] transpose(int[][] arr, int r1, int c1){
        int[][] a = new int[c1][r1];
        for (int i = 0; i < c1; i++) {
            for (int j = 0; j < r1; j++) {
                a[i][j] = arr[j][i];
            }
        }
        return a;
    }
    static void transposeInPlace(int[][] matrix, int r, int c){
        for (int i = 0; i < c; i++) {
            for (int j = i; j < r; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }
    static void reverseArray(int[] arr){
        int i =0, j = arr.length;
        while(i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = arr[i];
            i++;
            j--;
        }
    }
    static void rotate(int[][] arr, int n){
        transposeInPlace(arr,n,n);
        for (int i = 0; i < n; i++) {
            reverseArray(arr[i]);
        }
    }
    static int[][] pascal(int n){
        int[][] ans = new int[n][];
        for (int i = 0; i < n; i++) {
            ans[i] = new int[i+1];
            ans[i][0] = ans[i][i] = 1;
            for (int j = 1; j < i; j++) {
                ans[i][j] = ans[i-1][j] + ans[i-1][j-1];
            }
        }
        return ans;
    }
    static void printSpiralOrder(int[][] matrix,int r, int c){
        System.out.println("running");
        int topRow = 0, bottomRow = r-1, leftCol = 0, rightCol = c-1;
        int totalElements = 0;
        while(totalElements < r * c ) {
            // toprow
            for (int i = leftCol; i <= rightCol; i++) {
                System.out.print(matrix[topRow][i]+ " ");
                totalElements++;
            }
            topRow++;
            //rightcol
            for (int i = topRow; i <= bottomRow; i++) {
                System.out.print(matrix[i][rightCol]+" ");
                totalElements++;
            }
            rightCol--;
            //bottomRow
            for (int i = rightCol; i >= leftCol ; i--) {
                System.out.print(matrix[bottomRow][i]+" ");
                totalElements++;
            }
            bottomRow--;
            for (int i = bottomRow; i >= topRow ; i--) {
                System.out.print(matrix[i][leftCol]+" ");
                totalElements++;
            }
            leftCol++;
        }
    }
    static void targetSum(int[][] arr, int r1, int c1, int r2, int c2){
        int sum = 0;
        for (int i = r1-1; i < r2; i++) {
            for (int j = c1-1; j < c2; j++) {
                sum += arr[i][j];
            }
        }
        System.out.println(sum);
    }
    public static void main(String[] args) {
//        int[][] a = new int[2][3];
        System.out.print("Enter the no. of rows: ");
        Scanner sc = new Scanner(System.in);
        int r1 = sc.nextInt();
        System.out.print("Enter the no. of column: ");
        int c1 = sc.nextInt();
        System.out.println("Enter the first array");
        int[][] a = new int[r1][c1];
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter the coordinated/ row and column: ");
        System.out.println("r1");
        int r2 = sc.nextInt();
        System.out.println("c1");
        int c2 = sc.nextInt();
        System.out.println("r2, c2");
        int r3 = sc.nextInt();
        int c3 = sc.nextInt();
        System.out.println("Answer array is");
        targetSum(a,r2,c2,r3,c3);
//        printSpiralOrder(a,r1,c1);
//        System.out.print("Enter the no. of rows: ");
//        int r2 = sc.nextInt();
//        System.out.print("Enter the no. of column: ");
//        int c2 = sc.nextInt();
//        System.out.println("Enter the second array");
//        int[][] b = new int[r2][c2];
//        for (int i = 0; i < r2; i++) {
//            for (int j = 0; j < c2; j++) {
//                b[i][j] = sc.nextInt();
//            }
//        }
//        add(a,r1,c1,b,r2,c2);
//        for (int i = 0; i < r; i++) {
//            for (int j = 0; j < a[i].length; j++) {
//                System.out.print(a[i][j]+ " ");
//            }
//            System.out.println(" ");
//        }

    }
}
