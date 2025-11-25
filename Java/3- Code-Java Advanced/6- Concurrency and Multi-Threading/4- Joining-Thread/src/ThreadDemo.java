/*
    How we should know that the thread has been completed we should join thread.
    thread.join() waits for the thread to be completed successfully.
    It doesn't do anything during the waiting time.
 */
public class ThreadDemo {
    public static void show(){
        //get name of current thread
        System.out.println(Thread.currentThread().getName());

        Thread thread = new Thread(new DownloadFileTask());
        thread.start();

        try {
            thread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("File is scanned and ready!");


    }
}
