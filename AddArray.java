import java.util.Arrays;

public class AddArray {

    public static void main(String[] args) {
        int array[] = {5,6,7,8} ;
        int newArray[] = new int[array.length+1];//Created a new array with length same as first
        int newele = 9 ;
        for (int i = 0 ; i < array.length; i++){
            newArray[i] = array[i] ; //Copy all elements of first into second
        }
        //Add new element in the end  
        newArray[array.length]= newele ;
        System.out.println(Arrays.toString(newArray));
    }
}