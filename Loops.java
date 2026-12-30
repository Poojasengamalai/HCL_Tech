public class Loops {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }

        int n = 0;
        while (n < 10) {
            System.out.println(n);
            n++;
        }

        String[] names = {"Pooja", "Sanjai", "Devi", "Sengamalai"};
        for (String name : names) {
            System.out.print(name + " ");
        }
    }
}
