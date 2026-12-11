package folder_10;
import java.util.*;
public class exp_12 {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     List<Integer> student1 = new ArrayList<>();
     List<Integer> student2 = new ArrayList<>();
     List<Integer> student3 = new ArrayList<>();
     int n = sc.nextInt();

     for(int i=0;i<n;i++){
        student1.add(sc.nextInt());
     }
     for(int i=0;i<n;i++){
        student2.add(sc.nextInt());
     }
     for(int i=0;i<n;i++){
        student3.add(sc.nextInt());
     }
     
     List<Integer> CommonMarks = new ArrayList<>(student1);

     CommonMarks.retainAll(student2);
     CommonMarks.retainAll(student3);

     if(CommonMarks.isEmpty()){
        System.out.println("No common marks found");
     }else{
        System.out.println("common marks are" + CommonMarks);
     }
    }
}
