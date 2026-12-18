package folder_14;

public class ex_08 {
 public static void main(String[] args) {
    
 }
}

class animal{
    void eat(){
        System.out.println("eating");
    }
}
class fish extends animal{
    void sleep(){
        System.out.println("sleeping");
    }
}
class tuna extends fish{
    void fish(){
        System.out.println("fishing");
    }
}
class sharl extends fish{
    void swim(){
        System.out.println("swimming");
    }
}


class bird extends animal{
    void run(){
        System.out.println("running");
    }
}

class peackok extends  bird{
    void run(){
        System.out.println("running");
    }
}
class mamaml extends  animal{
    void work(){
        System.out.println("working");
    }
}
class dog extends mamaml{

}

class car extends  mamaml{

}
class human extends mamaml{
    
}
