package folder_11;
import java.util.*;
public class exp_09 {
    public static  int[][] transpose(int arr[][],int n,int m){
        int result[][] = new int[m][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                 result[j][i] = arr[i][j];
            }
        }
        return  result;

      
      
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
       int ans[][] =  transpose(arr, n, m);
       for(int i =0;i<m;i++){
        for(int j=0;j<n;j++){
            System.out.print(ans[i][j]+" ");
        }
        System.out.println();
       }

    }
}
