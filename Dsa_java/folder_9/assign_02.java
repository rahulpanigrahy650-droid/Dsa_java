package folder_9;

import java.util.*;

/**
 * assign_02
 */
public class assign_02 {

    public int min_search(int n,int arr[]){
        int left = 0;
        int right = n-1;

        while (left < right) {
            int mid = left + (right - left)/2;
            if(arr[mid] > arr[right]){
               left = mid+1;
            }

           

            else{
                right = mid ;
            }
        }
        return left;
    }

    public int search(int n ,int arr[],int target){
        // min will have index of minimum element of nums
        int min = min_search(n, arr);

        // find in sorted left
        if(arr[min] <= target && target <=arr[n-1]){
            return  search(min, arr, target);
        }


    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("enter array elements :");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }




    }
}