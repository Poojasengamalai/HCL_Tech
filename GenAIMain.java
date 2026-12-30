interface GenerativeAI{
    void generateAnswer();
}
class claude implements GenerativeAI{
    public void generateAnswer(){
        System.out.println("Claude: Here is your Answer..!");
    }
}
class chatGPT implements GenerativeAI{
    public void generateAnswer(){
        System.out.println("ChatGPT: Here is your Answer..!");
    }
}
class gemini implements GenerativeAI{
    public void generateAnswer(){
        System.out.println("Gemini: Here is your Answer..!");
    }
}

public class GenAIMain {
    public static void main(String[] args) {
        GenerativeAI ans = new chatGPT();
        ans.generateAnswer();
        GenerativeAI ans1 = new gemini();
        ans1.generateAnswer();
    }
}
