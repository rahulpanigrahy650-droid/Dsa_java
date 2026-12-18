package folder_14;

public class ex_10 {
    public static void main(String[] args) {
        queen q = new queen();
        q.moves();;
    }
}

interface chessplayer{
    void moves();
}

class queen implements chessplayer{
    public void moves(){
        System.out.println("xx");
    }
}

class rook implements  chessplayer{
    public void moves(){
        System.out.println("xyz");
    }
}
