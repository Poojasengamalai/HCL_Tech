class List {
    
    // int[] array = new int[10];  //for storing only integer datatype
    
    Object[] array = new Object[5];  // for storing any kind of datatype
    int count;

    public void add(int item){
        array[count] = item;
        count++;
    }
    public Object get(int index){
        return array[index];
    }
}

public class ListMain{
    public static void main(String[] args) {
        // List<Integer> num = new LinkedList<>();
        // List<String> str = new LinkedList<>();

        // List list = new List();
        // list.add(10);
        // list.add(20);
        // list.add(30);

        GenericList<Integer> gl = new GenericList<>();
        gl.add(10);
        gl.add(20);

        // GenericList<String> sl = new GenericList<>(); // it shows error as the GenericList now accepts only Numbers and not String 
        // sl.add("Pooja");
        // sl.add("Devi");

        System.out.println(gl.get(1));
        // System.out.println(sl.get(0));
    }
}