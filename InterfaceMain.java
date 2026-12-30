interface Payment1 {
    void pay();
}

class GooglePay implements Payment1{
    public void pay(){
        System.out.println("Paid using GPay");
    }
}
class PayTM implements Payment1{
    public void pay(){
        System.out.println("Paid using PayTM");
    }
}

public class InterfaceMain {
    public static void main(String[] args) {
        Payment1 payment = new PayTM();
        payment.pay();
    }
}
