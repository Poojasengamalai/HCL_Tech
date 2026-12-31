public class GC {
    public static void main(String[] args) {
        Student a = new Student("A");
        Student b = new Student("B");
        System.out.println(a);
        a = b;
        b = null;
    }
}
