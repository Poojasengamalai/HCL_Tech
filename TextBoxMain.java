class TextBox {
    private String text;
    private int textLength;
    public TextBox(String text){
        this.text = text;
    }
    public String getText(){
        return text;
    }
    public void setText(String text){
        this.text = text;
    }
    public int getTextLength(){
        return textLength;
    }
    public void setTextLength(int textLength){
        this.textLength = textLength;
    }
}


public class TextBoxMain {
    public static void main(String[] args) {
        TextBox tb1 = new TextBox("Hi!!!!");
        System.out.println(tb1.getText());
    }
}
