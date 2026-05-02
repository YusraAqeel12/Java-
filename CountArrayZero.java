//Swap An Array of 0 and 1 so that 0 are in first 
public class CountArrayZero {

    public static void main(String[] args) {
        int find = 0 ;
        int a [] = {1, 0, 1, 0, 0, 1} ;
        for(int i = 0 ; i < a.length ; i++){
            if (a[i] == 0) {
                int temp = a[find] ;
                a[find] = a[i] ;
                a[i] = temp ;
                find++ ; 
                
            }

        }
        
    }
}

//Sab sai pehlay 0 ko count karingay . Pkir array ko count of 0 sai minus kardingay
//Toh pata chal jaaigaa kitnay ones hain and then utnay 0 ko array kai shurur
//kai index mai rakh dingay This is First approch

/*Second Approach :Array ko traverse karingay jaha 0 hoga usko first index mai
*rakh dingay
Ist iteration ---> Notthinh happens
 */