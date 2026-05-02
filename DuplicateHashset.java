import java.util.HashSet;

public class DuplicateHashset {
    public static void main(String[] args) {
        int arr[] = {9,5,8,7,0,0,9,7,} ;
        HashSet <Integer> Seen = new HashSet<>() ;
        HashSet < Integer> Duplicate = new HashSet<>() ;
        for(int i  : arr){
            //agar seen mai duplicate hai toh duplicate mai store karo
            //seen.add try to add i in seen , if i is new it returns true , if i exists returns false
            //!Seen.add(i) if i could not be added :ie duplicate found
            if (!Seen.add(i)) {
                Duplicate.add(i) ;
                
            }

        }
        System.out.println(Seen);
    }
}


/*Key Concept — HashSet
A HashSet in Java only stores unique values.
If you try to add something that’s already in the set, the method add() will return false (because the element already exists).




*/
