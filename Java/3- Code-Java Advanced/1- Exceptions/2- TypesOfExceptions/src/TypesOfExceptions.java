import java.io.FileReader;

/*
    In java we have three types of exceptions i.e Checked, Unchecked and Error.
    Checked : Those which are checked at compile time by java run time evn. i.e FileNotFoundException.
    Unchecked: Those which are checked at run time by java run time evn. i.e NullPointerException, ArithmeticExcepton etc.
    Error: Those which occurs from outside of app. i.e Stack overflow we should terminate our program and tru to find
    the source of error.
 */
public class TypesOfExceptions {
    //Checked Exception:
    public static void show(){
        var reader = new FileReader("file.txt");
    }
    //Unchecked Exception:
    public static void display(){
        System.out.println(6 / 0);
    }
}
