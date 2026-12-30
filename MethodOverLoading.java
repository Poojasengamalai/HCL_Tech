class AddNumbers{
    public int add(int a, int b){
        return a + b;
    }
    public int add(int a, int b, int c){
        return a + b + c;
    }
    public int add(int a, int b, int c, int d){
        return a + b + c + d;
    }
}

public class MethodOverLoading {
    public static void main(String[] args) {
        AddNumbers addNum = new AddNumbers();
        System.out.println(addNum.add(4, 3));        
        System.out.println(addNum.add(4, 3, 5));        
    }
}
