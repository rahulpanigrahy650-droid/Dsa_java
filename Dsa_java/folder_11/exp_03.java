package folder_11;
import java.util.*;
public class exp_03 { // spiral matrix

    public static void spiral(int matrix[][],int n , int m){
        int startRow = 0;
        int endRow = n-1;
        int startCol = 0;
        int endCol = m-1;
        while(startRow <= endRow && startCol <=endCol){
            //top
            for(int j =startCol;j<=endCol;j++){
                System.out.print(matrix[startRow][j]);
            }
            //right
            for(int i = startRow+1;i<=endRow;i++){
                System.out.print(matrix[i][endCol]);
            }
            //bottom
            for(int j=endCol-1;j>=startCol;j--){
                if(startRow == endRow){
                    break;
                }
                System.out.print(matrix[endRow][j]);
            }
            //left
            for(int i =endRow-1;i>=startRow+1;i--){
                if(startCol == endCol){
                    break;
                }
                System.out.print(matrix[i][startCol]);
            }

            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int matrix[][] = new int [n][m];

        for(int i=0;i<n;i++){
            for(int  j=0;j<m;j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        //output
         for(int i=0;i<n;i++){
            for(int  j=0;j<m;j++){
                System.out.println(matrix[i][j]);
            }
        }

        spiral(matrix, n, m);
    }
    
}
