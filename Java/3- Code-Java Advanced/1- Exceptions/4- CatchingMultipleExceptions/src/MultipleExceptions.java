import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class MultipleExceptions {
    //Method 1:
    public static void show(){
        try{
            var reader = new FileReader("file.txt");
            var value = reader.read();
            new SimpleDateFormat().parse("");
        }
        catch (FileNotFoundException e){
            System.out.println("file not found.");
        }
        catch (IOException e){
            System.out.println("could not read data.");
        }
        catch (ParseException e){
            System.out.println("Parsing Error.");
        }
    }

//    Method 2:
    public static void display(){
        try{
            var reader = new FileReader("file.txt");
            var value = reader.read();
            new SimpleDateFormat().parse("");
        }
        catch (IOException | ParseException e){
            System.out.println("file not found.");
        }
    }

}
