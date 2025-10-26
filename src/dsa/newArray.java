package dsa;

class ArrayExample{

    void IntArray() {

        int[] arr = {10,20,30,40,50};
        int len = arr.length;
        System.out.println("The Length of the array is: "+ len);
        for (int i = 0; i < len; i++) {
            System.out.println("I am coming from For loop "+arr[i]);
        }
        int n = 0;
        while (n < len) {
            System.out.println("Iam Coimg from while: "+arr[n]);
            n++;

        }
        System.out.println(n);

    }

}

public class newArray {
    public static void main(String[] args) {
//        ArrayExample obj = new ArrayExample();
//        obj.IntArray();
    }
}
