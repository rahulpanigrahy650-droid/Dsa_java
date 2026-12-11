package folder_9;// buyandsell stock t.c = O(n)
// Dsa sheet no 8 ,addignment 3
import java.util.*;

public class exp_05 {


    public static int buyandsellstock(int n , int arr[]){
        int buyprice = Integer.MAX_VALUE;
        int maxprofit = 0;

        for(int i = 0;i<n;i++){
            if (buyprice<arr[i]){
                int profit = arr[i] - buyprice;
                maxprofit  =Math.max(maxprofit,profit);
                
            }
            else{
                buyprice = arr[i];
            }
        }

        return maxprofit;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter n : ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("enter elements : ");

        for(int i =0;i<n;i++){
            arr[i]  = sc.nextInt();
        }

        int result = buyandsellstock(n,arr);
        System.out.println("max profit : "+result);
    }
    
}


