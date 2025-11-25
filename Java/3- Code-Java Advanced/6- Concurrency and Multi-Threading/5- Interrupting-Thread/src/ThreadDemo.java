/*
    To interrupt/cancel a thread we could send and interrupt request by thread.interrupt()
    and listen for interrupt request and handle it.
 */
public class ThreadDemo {
    public static void show(){
            Thread thread = new Thread(new DownloadFileTask());
            thread.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        thread.interrupt();
    }
}