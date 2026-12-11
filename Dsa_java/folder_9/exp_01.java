package folder_9;// max_sub array(brute force) time complexity O(n3)
import java.util.*;
public class exp_01 {
    public static void max_subarray(int n,int arr[]){
        int curr_sum = 0;
        int max_sum = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int start = i;
            for(int j=i;j<n;j++){  
                int end = j;
                curr_sum = 0;
                for(int k=start;k<=end;k++){
                    curr_sum+=arr[k];
                }
                    System.out.println(curr_sum);
                    if(max_sum < curr_sum){
                        max_sum = curr_sum;
                      
                }
            }
        }
        System.out.println("max sum is :"+max_sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of an array :");
        int  n= sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter the elemnts of :");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        max_subarray(n, arr);
    }
}
