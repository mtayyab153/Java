/*
    There are four strategies for preventing race conditions i.e
    Confinement: Don't share common resource among threads. use a separate resource and combine all resources at last.

    Immutability: Multiple thread can't modify the common resource but only can read it.

    Synchronization: We can achieve synchronization through lock/critical-section i.e one thread can access shared
                    resource at a time.

    Atomic Objects: Threads can perform only one operation.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }
}