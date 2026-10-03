// Binary search using Recursion

package folder_8;

import java.util.*;

public class exp_04_1 {

    public static int binary_search(int n,int arr[],int low ,int high,int key){
         // base condition

         if(low>high){
            return -1;
         }

         //find middile index

         int mid = (low+high)/2;

         if(arr[mid] == key){

               return mid;
         } 
         
         if(key<arr[mid]){
            return binary_search(n, arr, low, mid-1, key);
         }

         return binary_search(n, arr,mid+1,high, key);
        
        }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter n  :");
        int n = sc.nextInt();

        System.out.println("enter key :");

        int key = sc.nextInt();

        int arr[] = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        int idx = binary_search(n, arr, 0, n-1, key);

        if(idx ==-1){
            System.out.println("item not found");
        }

        else{
            System.out.println("item found at :"+idx);
        }

    }
}
