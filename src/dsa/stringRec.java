package dsa;

import java.util.Scanner;

public class stringRec {
    static String removeString(String s,char a, int index){
        if(index == s.length()){
            return "";
        }
        String smallAns = removeString(s,a,index+1);

        char currChar = s.charAt(index);
        if(a != s.charAt(index)){
            return currChar + smallAns;
//            System.out.print(s.charAt(index));
        } else{
            return smallAns;
        }
//        removeString(s,a,index+1);
    }
    static String removeSecond(String a, int index){
        if (index == a.length()) {
            return "";
        }
        String smallAns = removeSecond(a, index+1);
        char currChar = a.charAt(index);
        if (currChar != 'a') {
            return currChar + smallAns;
        } else {
            return smallAns;
        }
    }
    static String reverseString(String s, int index){
        if (index == s.length()) return "";
        String smallAns = reverseString(s,index+1);
        return smallAns + s.charAt(index);
//        reverseString(s,index+1);
//        System.out.print(s.charAt(index));
    }
    static boolean isPalindrome(String s, int l, int r){
        if(l  >= r) return true;
        return(s.charAt(l) == s.charAt(r) && isPalindrome(s,l+1,r-1));
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
//        System.out.println(removeString(s,'a',0));
//        System.out.println(removeSecond(s,0));
//        reverseString(s,0);
        String rev = reverseString(s,0);
        if (rev.equals(s)) {
            System.out.printf("%s is Palindrome", s);
        } else{
            System.out.printf("%s is not Palindrome", s);
        }
        System.out.println(isPalindrome(s,0,s.length()-1));
//        System.out.println(s);
//        char ch = s.charAt(0);
//        for (int i = 0; i < s.length(); i++) {
//            System.out.println(s.charAt(i));
//        }
//
//        System.out.println(s.substring(2,4));
    }
}
