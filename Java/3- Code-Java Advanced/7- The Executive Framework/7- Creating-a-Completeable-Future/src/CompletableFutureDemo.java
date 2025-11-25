import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Supplier;

/*
    CompleteFuture class has two methods which we can use i.e
        runAsync() used when we don't want to return a value,
        supplyAsync() used when we want to return a value
    We don't have to shutdown the executor cz it is executed asynchronously.
    We can use the Future interface methods cz it is derived form it.
 */
public class CompletableFutureDemo {
    public static void show(){
        Runnable task = () -> System.out.println("hello");
        var future = CompletableFuture.runAsync(task);
        try {
            var result = future.get();
            System.out.println(result);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

    }

    public static void display(){
        Supplier<Integer> task = () -> 1;
        var future = CompletableFuture.supplyAsync(task);
        try {
            var result = future.get();
            System.out.println(result);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

    }
}
