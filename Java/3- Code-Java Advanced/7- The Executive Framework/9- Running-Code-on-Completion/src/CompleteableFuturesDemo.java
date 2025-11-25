import java.util.concurrent.CompletableFuture;

/*
    Sometimes we want to run code when an asynchronous task is completed.
    so we have two methods i.e
    .thenRun() -> runs task on main thread
    .thenRunAsync() -> runs task on separate thread
 */
public class CompleteableFuturesDemo {
    public static void show(){
        var future = CompletableFuture.supplyAsync(() -> 1);
        future.thenRun(() -> {
            System.out.println(Thread.currentThread().getName());
            System.out.println("Done!");
        });
    }

    public static void display(){
        var future = CompletableFuture.supplyAsync(() -> 1);
        future.thenRunAsync(() -> {
            System.out.println(Thread.currentThread().getName());
            System.out.println("Done!");
        });
    }
}
