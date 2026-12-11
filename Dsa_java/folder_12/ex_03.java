package folder_12;
import java.util.*;
public class ex_03 {// subString
    public static String substring(String s,int si,int ei){
        String substr = "";
        for(int i=si;i<ei;i++){
             substr+=s.charAt(i);
        }
        return  substr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
          String s = sc.nextLine();
          System.out.println(s.substring(0,5));
          
        System.out.println(substring(s,0,5));

    }
}
