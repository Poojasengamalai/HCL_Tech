abstract class Payment {
    abstract void pay();

    public void validatePassword() {
        System.out.println("Password validated.");
    }
}
class GooglePay extends Payment{
    public void pay() {
        System.out.println("Paid using google pay.");
    }
}
public class PaymentMain {
    public static void main(String[] args) {
      Payment payment = new GooglePay();
      payment.pay();
    }
}