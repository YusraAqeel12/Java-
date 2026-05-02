import java.util.HashMap;
import java.util.Map;

//Find Duplicate Occurence in a hashmap
public class OccurenceHashMap {

    public static void main(String[] args) {
        int arr [] = {5,5,6,7,8,9,8} ;
        Map < Integer , Integer> hm = new HashMap< Integer , Integer >()  ;

/* containsKey(num) checks if the element exists.
If it exists → get the old count with map.get(num) and add 1.
If it doesn’t exist → put 1 as the first count. */        
        
        for(int i : arr){
            if (hm.containsKey(i)) {
                hm.put(i, hm.get(i)+1) ;
            }
            else{
                hm.put(i,1) ;
            }

        }
         System.out.println("Element Frequencies: " + hm);

    }
}