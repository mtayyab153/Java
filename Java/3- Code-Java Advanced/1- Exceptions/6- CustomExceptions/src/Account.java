public class Account {
    private float balance;

    public void withdraw(float value) throws InsufficientFundsException{
        if(value > balance)
            throw new InsufficientFundsException();
    }
}
