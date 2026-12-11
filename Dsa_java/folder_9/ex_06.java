package folder_9; // kadans algorithem of max subarray if all numbers are -ve
import java.util.*;
/**
 * ex_06
 */
public class ex_06 {

    public static void kadans(int n,int arr[]){
        int negetive_count = 0;
        int max = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            if(arr[i] < 0){
                negetive_count+=1;
            }
            if(arr[i] > max){
                max = arr[i];
            }
        }

        if(negetive_count == n){
            System.out.println("our maximum subarray sum is : "+max);
            return ;
            
        }

        int ms = Integer.MIN_VALUE;
        int cs = 0;
        for(int i=0;i<n;i++){
        
            cs+=arr[i];
            if(cs <0){
                cs = 0;
            }
            ms = Math.max(cs,ms);
        } 
        System.out.println("our max subarray sum is : "+ms);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter n : ");

        int n  = sc.nextInt();
        int arr[] = new int[n];


        System.out.println("enter elements : ");

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        kadans(n, arr);
        
    }
}