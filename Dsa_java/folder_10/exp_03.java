// insertion sort   t.c = o(n^2)

package folder_10;
import java.util.*;

public class exp_03 {

    public static void insertionsort(int n,int arr[]){
        for(int i=1;i<n;i++){
            int curr = arr[i];
            int prev = i-1;

            // finding out  the correct  pos to insert

            while(prev >=0 && arr[prev] > curr){
                     arr[prev+1] = arr[prev];
                     prev--;
            }

            //insertion

            arr[prev+1] = curr;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n : ");
        int n = sc.nextInt();

        int arr[] = new  int[n];
        System.out.println("enter elements : ");

        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        
        insertionsort(n, arr);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
    
}
