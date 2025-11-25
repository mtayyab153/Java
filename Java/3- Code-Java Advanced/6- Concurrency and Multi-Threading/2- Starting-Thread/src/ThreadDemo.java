/*
    To start we must first create a thread, and then we can start it by thread.start();
 */
public class ThreadDemo {
    public static void show(){
        //get name of current thread
        System.out.println(Thread.currentThread().getName());

        for (int i = 0; i < 10; i++) {
            Thread thread = new Thread(new DownloadFileTask());
            thread.start();
        }
    }
}
