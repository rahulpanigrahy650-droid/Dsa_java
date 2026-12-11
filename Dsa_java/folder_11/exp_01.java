package folder_11;
import java.util.*;
public class exp_01 {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int matrix[][] = new int[3][3];
    int n = matrix.length;
    int m = matrix[0].length;

    // input
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            matrix[i][j] = sc.nextInt();
        }
    }
    
    // output
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            System.out.print(matrix[i][j]+" ");
        }
        System.out.println();
    }
   } 
}
