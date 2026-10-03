package folder_8; //pair
import java.util.*;
public class exp_06 {
    public static void pair(int n,int arr[]){
        int tp =0;
        for(int i=0;i<n;i++){
            int curr = arr[i];
            for(int j=i+1;j<n;j++){
                System.out.println("("+curr+","+arr[j]+")");
                
            }
            tp++;
            System.out.println(" ");
          
        }
          System.out.println("total pair is:"+tp);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter  size of array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elemnts of array :");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
             pair(n, arr);
    }
}
