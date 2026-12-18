package folder_14;
import java.util.*;
public class ex_03 {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        student_2 s1 = new student_2();
        s1.name = "raj";
        s1.roll = 89;
        s1.password = "asadsf";

        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 100;
        student_2 s2 = new student_2(s1); // copy
        s2.password = "xyz";
        s1.marks[2] = 80;
        for(int i=0;i<3;i++){
            System.out.println(s2.marks[i]);
        }
    }
}

class student_2{
        String name;
        int roll;
        String password;
        int marks[];

        student_2(){
            marks = new int[3];
        }
         //shallow copy constructor
        student_2(student_2 s1){ 
          this.name = s1.name;
          this.roll = s1.roll;
          this.marks =s1.marks; // copying refrence
        }


        student_2( String name){
            this.name = name;
        }
        student_2(int roll){
            this.roll = roll;
        }

    }