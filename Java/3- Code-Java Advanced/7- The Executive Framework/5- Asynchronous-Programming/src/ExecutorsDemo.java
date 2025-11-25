import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

/*
    In our current implementation the get() method is a blocking method which means that it waits for other
    threads to complete. So we are waiting our main thread for other threads which is not good.
    So we have use Asynchronous Programming i.e Non-Blocking through which our main thread will not wait for long.
    Think of restaurant when you goes to it the waiter takes uour order and sent it to chef and he does not
    wait for your order before serving new guest.
    In java we can implement asynchronous programming through CompletebleFuture interfaces which we would see next.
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
