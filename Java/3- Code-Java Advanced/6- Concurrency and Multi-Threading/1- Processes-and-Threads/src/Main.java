/*
    Process: Process is an instance of an application/program e.g Apps like code editor, music player etc.
    Thread: Thread is a sequence/thread of instructions. A process can contain one or more threads.
    Java Program use two threads i.e
        Main Thread: It is used to run our main program/class.
        Garbage Collector: It is used to remove unwanted objects form memory.
    Concurrency: When processor executes multiple processes at the same time.
    Multi-Threading: When multiple process are executed at the same time.
 */
public class Main {
    public static void main(String[] args) {
        //get no of active threads
        System.out.println(Thread.activeCount());

        //get total no of threads
        System.out.println(Runtime.getRuntime().availableProcessors());
        System.out.println("Hello world!");
    }
}