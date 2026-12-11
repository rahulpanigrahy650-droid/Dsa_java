package folder_10;
import java.util.*;
public class exp_09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int s1[] = new int[n];
        int s2[] = new int[n];
        int s3[] = new int[n];

        System.out.println("enter s1 mark :");
        for(int i=0;i<n;i++){
            s1[i] = sc.nextInt();
        }
        System.out.println("enter s2 mark :");
        for(int i=0;i<n;i++){
            s2[i] = sc.nextInt();
        }
        System.out.println("enter s3 mark :");
        for(int i=0;i<n;i++){
            s3[i] = sc.nextInt();
        }

       for(int i=0;i<n;i++){
          for(int j=0;j<n;j++){
            if(s1[i] == s2[j]){
                for(int k=0;k<n;k++){
                    if(s1[i] == s3[k]){
                        System.out.println("the common marks among three students :"+s1[i]+" ");
                    }
                }

            }
            
          }

    }
    sc.close();
}
}
