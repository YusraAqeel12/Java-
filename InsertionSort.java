import java.util.Arrays;

public class InsertionSort {

    public static void main(String[] args) {
        int arr[] = {1,8,9,4,2};
        for(int i =1  ; i < arr.length ; i++){
            int key = arr[i] ; //Key ki value array ki first position hogi ;
            int j=i-1 ;
            while (j >= 0 && arr[j] > key) {
                arr[j+1] = arr[j] ;
                j-- ;
                
            }
            arr[j+1] = key ;

        }
        System.out.println(Arrays.toString(arr));
        
    }
}

//Key element consider kartay hain aur usko pechlay elements sai compare kartay hain
/*Key element here is 1 aur agra element key sai bara hai toh usko insert kartay hain
  key element ki jagah per  
  */
