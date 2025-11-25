public class TextBox extends UIControl{
    private String text;

    public TextBox() {
        super(true);
        System.out.println("TExt Box Class.");
    }

    public void setText(String text){
        this.text = text;
    }

    public void clearText(){
        text = "";
    }
}

