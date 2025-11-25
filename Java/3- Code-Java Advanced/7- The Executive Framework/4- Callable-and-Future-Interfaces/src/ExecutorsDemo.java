import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

/*
    Sometimes we want to return a value. So we can use Callable Interface.
    Callable Interface: An interface that returns a value.
    Future Interface: An interface that stores the result to the operation that we will use in the future/later.
                        So future operations are not executed immediately.
 */
public class ExecutorsDemo {
    public static void show(){
        var executor = Executors.newFixedThreadPool(2);

        try {
            var future = executor.submit(() -> {
                System.out.println("Hello");
                return 1;
            });
        }
        finally {
            executor.shutdown();
        }
    }

    public static void display(){
        var executor = Executors.newFixedThreadPool(2);

        try {
            var future = executor.submit(() -> {
                LongTask.simulate();
                return 1;
            });

            System.out.println("Do More Work!!!");
            try {
                var result = future.get();
                System.out.println(result);
            } catch (InterruptedException | ExecutionException e) {
                throw new RuntimeException(e);
            }
        }
        finally {
            executor.shutdown();
        }
    }
}
