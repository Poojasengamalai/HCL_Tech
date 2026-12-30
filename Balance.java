public class Balance {
    public static void main(String[] args) {
        try {
            Wallet wallet = new Wallet(200);
            wallet.pay(400);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
    }
}