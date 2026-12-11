package folder_8;
import java.util.*;
public class exp_03 {
    public static void max_min(int n,int arr[]){
       // int max = arr[0];
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i] > max){
                max = arr[i]; 
            }

            if (min > arr[i]){
                min  = arr[i];
            }


        }
    
        
        System.out.println("largest element in array is: "+max);
        System.out.println("smallest element in array is : "+min);
     }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter size of an array :");
        int n= sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements in array :");
        for(int i= 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
          max_min(n, arr);

    }
}

