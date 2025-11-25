import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/*
    Sometimes we want to use a default value when an exception is thrown by the CompleteableFuture inteface.
    So we can do that.
 */
public class CompleteFuturesDemo {
    public static void show(){
        var future = CompletableFuture.supplyAsync(() -> {
            System.out.println("Getting the current weather,");
            throw new IllegalStateException();
        });

        try {
            var temperature = future.exceptionally(ex -> 1).get();
            System.out.println(temperature);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}
