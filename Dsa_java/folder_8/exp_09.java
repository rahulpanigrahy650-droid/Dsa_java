package folder_8; // pairs in array
import java.util.*;
public class exp_09 {

    public static void printpairs(int arr [],int n){
        int tp =0;
        for(int i =0 ;i<n;i++){
            int curr = arr[i]; //2,4,6,8

            for(int j =i+1;j<n;j++){
                System.out.println("("+ curr + ","+ arr[j]+")");
                tp++;

            }
            System.out.println();
        }
        System.out.println("total pair : "+ tp);
    }

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();

        }
        printpairs(arr, n);

    }
    
}
