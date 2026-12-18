package folder_14;

public class ex_09 {
    public static void main(String[] args) {
        horse h = new horse();
        h.eat();
        h.walk();

        chicken c = new chicken();
        c.eat();
        c.walk();
    }
}

abstract class animal{
    void eat(){
        System.out.println("eating");
    }

    abstract void walk();
}

class horse extends animal{
    void walk(){
        System.out.println("walking");
    }
}

class chicken extends animal{
    void walk(){
        System.out.println("walking in 2 legs");
    }
}
