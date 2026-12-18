package folder_14;
/**
 * ex_05
 */
public class ex_07 {//Hierachial inheritance

    public static void main(String[] args) {
      dog d = new dog();
      d.eat();
      mamal m = new mamal();
      m.breathe();
      
    }
}
//base class
class animal{
    String color;

    void eat(){
        System.out.println("eats");
    }

    void breathe(){
        System.out.println("breaths");
    }
}
class mamal extends animal{
    int legs;
}
class dog extends animal{
    String breed;
}
