package folder_11;
import java.util.*;
public class exp_08 {
    public static void sum(int arr[][]){
        int sum = 0;
        if(arr.length <2){
            System.out.println("matrix dont have 2nd row");
        }
            for(int j =0;j<arr[0].length;j++){
                sum+=arr[1][j];
            }
        
        System.out.println("sum of 2nd row is : "+sum);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int m =sc.nextInt();
       

        int arr[][] = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        sum(arr);
    }
}
