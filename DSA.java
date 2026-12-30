import java.util.*;
public class DSA {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        LinkedList<Integer> reverse = new LinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.addFirst(5);
        list.addLast(40);
        System.out.println(list);
        list.remove(3);
        System.out.println(list);

        // System.out.println(list.reversed());

        Stack<Integer> stack = new Stack<>();

        stack.push(list.removeFirst());
        stack.push(list.removeFirst());
        stack.push(list.removeFirst());
        stack.push(list.removeFirst());
        System.out.println(stack);

        reverse.add(stack.pop());
        reverse.add(stack.pop());
        reverse.add(stack.pop());
        reverse.add(stack.pop());

        // stack.push(1);
        // stack.push(2);
        // stack.push(3);
        // stack.push(4);
        // stack.push(5);
        // System.out.println(reverse);  
        
        // for(int number : list){
        //     stack.push(number);
        // }
        // System.out.println(stack);

        System.out.println(reverse);
    }
}