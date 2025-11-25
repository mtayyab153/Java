import java.io.FileNotFoundException;
import java.io.FileReader;

public class CatchingExceptions {
    public static void show(){
        try {
            var reader = new FileReader("file.txt");
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }


    }
}
