package folder_14;

import java.util.Scanner;

public class ex_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String x = sc.nextLine();
        pen p1 = new  pen();
        p1.setcolor(x);
        System.out.println(p1.getColor());

        Bankaccount b = new Bankaccount();
        b.username = "rahul";
        b.setpass("xvfe");

        student s1 = new student();

    }
}

class Bankaccount{
    public String username;
    private String password;
    void setpass(String pad){ 

        pad = password;
    }

}
class student{
    String name;
    int roll;
    
    student(){
        System.out.println("constructor is called");
    }
}

class pen{
       private String color ;

       String getColor(){
        return  this.color;
       }
       void setcolor(String newcolor){
        this.color = newcolor;
       }
}
