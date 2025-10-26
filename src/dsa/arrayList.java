package dsa;

import java.util.ArrayList;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<Integer> l1 = new ArrayList<>();
        //add new element
        l1.add(5);
        l1.add(2);
        l1.add(1);
        l1.add(3);

        //get an element at index i
        System.out.println(l1.get(1));
        //print with loop
        for (int i = 0; i < l1.size(); i++) {
            System.out.println(l1.get(i));
        }

        //printing the array list directly
        System.out.println(l1); // [5 2 1 3]

        //adding element at some index i
        l1.add(1, 100);
        System.out.println(l1); // [5 100 2 1 3]

        //modifying element at an index i
        l1.set(1, 10);
        System.out.println(l1); // [5 10 2 1 3]

        //removing an element at index i
        l1.remove(1);

        //removing an element e
        l1.remove(Integer.valueOf(1));
        // this return a boolean and we can chcek it too by
        System.out.println(l1.remove(Integer.valueOf(1)));

        //checking if an element exists
        boolean ans = l1.contains(Integer.valueOf(2));

        // if you donot specify class , you cna put anything inside
        ArrayList l = new ArrayList();
        l.add("pqres");
        l.add(1);
        l.add(true);
        System.out.println(l);

    }
}
