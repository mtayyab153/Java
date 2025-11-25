/* Question: Why interface?
   Answer:
   1. Java doesn't support multiple inheritance and can be achieved via interface only
   2. All functions must be public only
   3. Doesn't contain any constructor
   4. Contains only abstract/normal functions with no body definitions
   5. The functions must be implemented in the derived classes otherwise will return an error
   6. No need to define variables in interface/ but you can use it but wisely.
   7. No class keyword with the interface
*/

public class Main {
    public static void main(String[] args) {
        var t = new TestingTwo();
        t.funcOne();
        t.funcTwo();
    }
}