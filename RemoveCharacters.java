public class RemoveCharacters {
    public static void main(String[] args) {
        String A = "testAutomation&&909" ;
        String Result = "";
        //A.tochararray cannot be used here 
        for(int i = 0 ; i < A.length() ; i++){
            char ch = A.charAt(i) ;
            // ||Check if the character is lower , upper , or a digit if it is so append it in result
            // && Check if the character is greater than A or Lower than Z
               
            if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9')){
                Result=Result+ch ;
            }

        }
        System.out.println(Result);
    }
}

/*  && Logical And ---Check if both the conditions are true
    || Check if only one condition is true
 * 
 * 
 */