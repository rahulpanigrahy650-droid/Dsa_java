/* binomial coefficient = n!/r!(n-r)! */

package folder_5;
import java.util.*;
public class exp_04 {
      public double factorial(double n){
        double fact =1;
      
       for(int i=1;i<=n;i++){
          fact*=i;
       }
        return fact;
    }
    public  double binomialcoefficient(double n,double r){
        return factorial(n)/(factorial(r)*factorial(n-r));
    }

    public static void main(String[] args) {
        exp_04 c = new exp_04(); 
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a  :");
        double a = sc.nextInt();
        System.out.println("enter b :");
        double b = sc.nextInt();
        double result_1 = c.binomialcoefficient( a, b);
        System.out.println("binomialcoefficent is :"+result_1);
    }
}
 // instead of double we use long data type bcz double may give error for large values.