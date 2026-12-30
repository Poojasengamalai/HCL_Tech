// public class GenericList<T> { // supports all data type

// public class GenericList<T extends Number> {  // supports only Numbers and not other like String or char, etc.,
    
public class GenericList<T extends Comparable> {
    
    T[] items = (T[])new Object[10];  // -> suports any datatype
    int count;
    public void add(T item){
        items[count] = item;
        count++;
    }

    public T get(int index){
        return items[index];
    }
}
