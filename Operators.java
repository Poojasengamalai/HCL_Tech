public class Operators {
    public static void main(String[] args) {
        int num1 = 45;
        int num2 = 63;
        System.out.println(num1/num2);
        System.out.println((float)num1/num2);

        // Arithmetic: +, -, *, /, %
        // Relational: >, <, >=, <=, !=, ==
        // Logical: &&, ||, !
        // Assignment: =, +=, -=, *=, /=
        // Step: ++, --
        // Ternary: ? :

        int mark = 57;
        String result = mark >= 50 ? "Pass" : "Fail";
        System.out.println(result);

        boolean techKnowledge = false;
        String placed = techKnowledge == true ? "Placed" : "Not Eligible";
        System.out.println(placed);

        String color = "Red";
        String Signal = color == "Green" ? "Go" : "Don't Go";
        System.out.println(Signal);
    }
}
