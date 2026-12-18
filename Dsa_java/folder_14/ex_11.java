package folder_14;

public class ex_11 {
    public static void main(String[] args) {
        bear b = new bear();
        b.eatplants();
        b.eatmeats();
    }
}

interface herbivore{
   public abstract void eatplants();
}


interface carnivore {

    public abstract void eatmeats();
}

class bear implements  herbivore,carnivore{
    public void eatplants(){
        System.out.println("bear eat plants");
    }

    public void eatmeats(){
        System.out.println("bear eat meat");
    }
}