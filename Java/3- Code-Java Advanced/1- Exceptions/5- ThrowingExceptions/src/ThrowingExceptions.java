import java.io.IOException;

public class ThrowingExceptions {
    //throwing unchecked exception
    public static void show(){
        var account = new Account();
        account.deposit(-1);
    }

    //throwing checked exception
    public static void display(){
        var account = new Account();
        try {
            account.deposits(-1);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
