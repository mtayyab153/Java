//Coupling is the level of dependency between classes.
//Only make those methods public which are used by main class , else make private.
//Reducing Coupling provides deep abstraction.
public class Main {
    public static void main(String[] args) {
        var browser = new Browser();
        browser.navigate("198393803");
    }
}