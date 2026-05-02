public class Palindrome {
    public static void main(String[] args) {
        String a = "madam";
        String result = "";

        // Reverse the string
        for (int i = a.length() - 1; i >= 0; i--) {
            result = result + a.charAt(i);
        }

        System.out.println("Reversed: " + result);

        // Check if it's a palindrome
    //    In Java, == compares memory addresses, not actual text. You must use .equals().
        if (a.equals(result)) {
            System.out.println("It's a palindrome!");
        } else {
            System.out.println("It's not a palindrome.");
        }
    }
}