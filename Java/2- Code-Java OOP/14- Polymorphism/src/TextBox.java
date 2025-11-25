public class TextBox extends UIControl{
    private String text;

    @Override
    public void render() {
        System.out.println("Text Box Class.");
    }

    public void setText(String text){
        this.text = text;
    }

    public void clearText(){
        text = "";
    }
}

