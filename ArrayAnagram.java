//Java Program to check if the Two arrays are anagram or not 

import java.util.Arrays;

public class ArrayAnagram{
    public static void main(String[] args) {
        int arrayone[] = {9, 8, 0};
        int arraytwo[] = {7, 8, 9};

        if (arrayone.length != arraytwo.length) {
            System.out.println("NOT AN ANAGRAM");
            return;
        }

        Arrays.sort(arrayone);
        Arrays.sort(arraytwo);
//Arrays.equals() checks if all elements in both arrays match in order.
        if (Arrays.equals(arrayone, arraytwo)) {
            System.out.println("IS AN ANAGRAM");
        } else {
            System.out.println("NOT AN ANAGRAM");
        }
    }
}
/*if(arrayone[i] ==  arraytwo[i]){
isanagram = true ; //This loop ,matches if onl;y one element is also true
                 */