import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Customer> customer = new ArrayList<>();

        customer.add(new Customer("c"));
        customer.add(new Customer("b"));
        customer.add(new Customer("a"));

        Collections.sort(customer);
        System.out.println(customer);

    }
}