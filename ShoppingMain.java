class Shopping{
    public void payment(){
        System.out.println("Paid");
    }
}
class Grocerry extends Shopping{
    public void vegetables(){
        System.out.println("Bought vegetables");
    }
}
class Stationary extends Shopping {
    public void pencilBox(){
        System.out.println("Bought PencilBox");
    }
}

public class ShoppingMain {
    public static void main(String[] args) {
        Stationary st = new Stationary();
        st.pencilBox();;
        st.payment();
    }
}

