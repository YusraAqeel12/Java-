// program to swap without third varible
public class SwapWithoutThird {

    public static void main(String[] args) {
        String A = "hello" ;
        String B = "world" ;
        System.out.println(A);
         System.out.println(B);
         A = A+B ;//helloworld
         B=A.substring(0,A.length()-B.length()) ;  //hello    A.substring(0, 5) → "Hello"
         A=A.substring(B.length()) ;//extract last 5 characters in A A.substring(5) → "HelloWorld".substring(5) → "World"
         System.out.println(A);
         System.out.println(B);
    }
}