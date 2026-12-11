package folder_9; //printing subarray -- Prefix sum, t.c = o(n^2)
import java.util.*;
public class exp_02 {
    public static void subarray(int n,int arr[]){
        int currsum = 0;
        int max_sum = Integer.MIN_VALUE;
        int prefix[] =  new int[n];


        //calculate prefix array

        prefix[0] = arr[0];

        for(int i =1;i<prefix.length;i++){  
            prefix[i]  =  prefix[i-1]+arr[i];
        }

        for(int i=0;i<n;i++){
             int start = i;
            for(int j=i;j<n;j++){
                int end = j;
                currsum = start == 0? prefix[end]: prefix[end] - prefix[start-1];  // subarray sum

                if(max_sum < currsum){
                    max_sum = currsum;
                }
            }
        
        }

        System.out.println("max sum = "+max_sum);
    
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size :");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elemets in array :");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        subarray(n, arr);
    }
}
 
    
