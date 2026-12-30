import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class List_Map {
    public static void main(String[] args) {
        List<String> list = new LinkedList<>();
        list.add("Pooja");
        list.add("Devi");
        System.out.println(list);
        
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Pooja");
        map.put(2, "Devi");
        System.out.println(map);
    }
}
