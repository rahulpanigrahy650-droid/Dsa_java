package folder_11;
import java.util.*;
public class ex_05 {
     //t.c =0(n+m)
    public static  boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[0].length-1;

        while(row<matrix.length && col>=0){
            if( target == matrix[row][col]){
                System.out.println("item found at"+row+","+col);
              return true;
            }
            else if( target <matrix[row][col]){
                col--;
            }
            else
            row++;
        }
        System.out.println("item not found");
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int target = sc.nextInt();
        int n = sc.nextInt();
        int m  = sc.nextInt();
        int arr[][] = new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        searchMatrix(arr,target);

            
    }
    }

