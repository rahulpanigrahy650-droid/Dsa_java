package folder_8; //printing subarray
import java.util.*;
public class exp_07 {
    public static void subarray(int n,int arr[]){
        int ts=0;
        for(int i=0;i<n;i++){
             int start = i;
            for(int j=i;j<n;j++){
                int end = j;
                for(int k=start;k<=end;k++){ // print
                    ts++;
                    System.out.print(arr[k]+" "); // sub array
                    
                }
                System.out.println(" ");
            }
            System.out.println(" ");
        }

        System.out.println("total count : "+ts);
    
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
