import java.util.concurrent.CompletableFuture;

/*
    When we want to run synchronous code asynchronously simple pass synchronous code through CompletableFuture interface.
 */
public class MailService {
    //synchronous code
    public void send(){
        LongTask.simulate();
        System.out.println("Mail was sent!");
    }

    //Asynchronous code
    public CompletableFuture<Void> sendAsync(){
        return CompletableFuture.runAsync(() -> send());
    }
}
