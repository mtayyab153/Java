public class Main {
    public static void main(String[] args) {

//        here we have over-ride the toString() method
        var textBox = new TextBox();
        System.out.println(textBox.toString());
        textBox.setText("HI");
        System.out.println(textBox.toString());

    }
}