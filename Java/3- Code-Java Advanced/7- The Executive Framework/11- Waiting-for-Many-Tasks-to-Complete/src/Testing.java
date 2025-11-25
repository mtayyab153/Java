import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/*
    Sometimes we want to wait for manu task before executing other tasks
    so we can do it.
    use anyOf() method to wait for specific task.
 */
public class Testing {
    public static void show(){
        var first = CompletableFuture.supplyAsync(() -> 1);
        var second = CompletableFuture.supplyAsync(() -> 2);
        var third = CompletableFuture.supplyAsync(() -> 3);

        var all = CompletableFuture.allOf(first,second,third);
        all.thenRun(() -> {
            try {
                var firstResult = first.get();
                System.out.println(firstResult);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
            System.out.println("All Tasks Completed Successfully");
        });

    }
}
