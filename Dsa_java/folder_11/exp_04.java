package folder_11;
import java.util.*;
public class exp_04 { //sum of digonal(brute force )
    public  static int dig_sum(int arr[][])
    {
        int sum =0;
        for(int i=0;i<arr.length;i++){
           for(int j=0;j<arr.length-1;j++){
             if(i == j){
                sum+=arr[i][j];
             }
             else if(i+j ==arr.length-1){
                sum+=arr[i][j];
             }


           }
        }
        return  sum;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m  = sc.nextInt();
        int arr[][] = new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int res = dig_sum(arr);
        System.out.println("sum of digonal is :"+res);

    }
}
