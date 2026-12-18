package folder_14;
/**
 * ex_05
 */
public class ex_06 {//multilevel inheritance

    public static void main(String[] args) {
      dog d = new dog();
      d.eat();
      d.legs = 4;
      System.out.println(d.legs);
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
class dog extends mamal{
    String breed;
}