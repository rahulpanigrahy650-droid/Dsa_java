package folder_9;  // sum of max subarray using kadanes algorithem
import java.util.*;
public class exp_03 {


    public static void kadanes(int n,int arr[]){
        int ms = Integer.MIN_VALUE;
        int cs = 0;

        for(int i=0;i<n;i++){
            cs+=arr[i];
            if(cs < 0){
                cs = 0;
            }
            ms = Math.max(cs, ms);
        }

        System.out.println("our max subarray sum is :"+ms);
    }
    
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);

        System.out.println("enter n  :");

        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("enter elements : ");

        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        kadanes(n, arr);


    }
}
