package folder_14;
/**
 * ex_05
 */
public class ex_05 {//single level inheritance

    public static void main(String[] args) {
        fish f = new fish();
        f.eat();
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

//derived class
class fish extends animal{
    int fins;

    void  swim(){
        System.out.println("swims in water");
    }
}