import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/*
    Executors are used to implement thread pools is java.
    Steps involved are:
        1. Create Thread Pool
        2. Submit Task(s)
        3. Shutdown executor

    The best practice is to used executors with try final blocks to avoid errors.
 */
public class ExecutorsDemo {
    public static void show(){

        //thread creation
        var executor = Executors.newFixedThreadPool(2);

        //submitting task
        try{
            executor.submit(() -> {
                System.out.println(Thread.currentThread().getName());
            });
        }
        //shutdown executor
        finally {
            executor.shutdown();
        }


    }
}
