public class Wallet {
    private int balance;

    public Wallet(int balance) {
        this.balance = balance;
    }
    public void pay(int amount) throws InsufficientBalanceException{  //to handle the thrown custom exception
        if(amount < 0){
            throw new IllegalArgumentException("Amount Cannot be less than zero");
        } else if(amount > balance) {
            throw new InsufficientBalanceException();
        }
        balance -= amount;
    }
}

class InsufficientBalanceException extends Exception{   //Creating custom exception
    public InsufficientBalanceException(){
        super();
    }
}