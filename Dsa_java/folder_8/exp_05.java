package folder_8; //reverse array
import java.util.*;
public class exp_05 {
    public static void reverse(int n,int arr[]){
        int start =0 ;
        int end = n-1;
        while(start < end){ // not using<= cuz if then start= end
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;    
            start ++;
            end --;
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of an array :");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter the elements in array :");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
         reverse(n,arr);

         for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
         }
    }
    
}
