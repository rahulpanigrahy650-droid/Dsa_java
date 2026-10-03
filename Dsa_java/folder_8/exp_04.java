package folder_8; // binary search ++++++
import java.util.*;
public class exp_04 {
    public static int binary_serch(int n,int arr[],int key) {
          int start = 0;
          int end  = n-1;
         
          while(start <=end){
             int mid = (start + end)/2;
            if( arr[mid] == key){
                return mid;
            }
            if( arr[mid] < key){
                start  = mid+1;
            }
            else{
                end = mid -1;
            }
          }
          return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of an array :");
        int n= sc.nextInt();
        int arr[] = new int [n];
        System.out.println("enter the elemnts in an array :");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("enter the key to be searched :");
        int key = sc.nextInt();
        int ans = binary_serch(n, arr,key );
        if(ans == -1){
                   System.out.println("key not found in array ");
        }else{
                    System.out.println("the key is is found at index :"+ans);
        }
 

    }
}
