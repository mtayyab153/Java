import java.io.IOException;

public class Account {
    //throwing unchecked exception
    public void deposit(float value){
        if(value <= 0)
            throw new IllegalArgumentException();
    }
    //throwing checked exception
    public void deposits(float value) throws IOException{
        if(value <= 0)
            throw new IOException();
    }
}
