package folder_14;
import java.util.*;
public class ex_02 {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        student_1 s1 = new student_1();
        student_1 s2 = new student_1("rahul");
        student_1 s3 = new student_1(122);
    }
}

class student_1{
        String name;
        int roll;

        student_1(){
            System.out.println("constructor is called");
        }
        student_1( String name){
            this.name = name;
        }
        student_1(int roll){
            this.roll = roll;
        }

    }

