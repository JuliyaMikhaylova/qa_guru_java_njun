package mail.njun;

public class Main {
    public static void main(String[] args) {

        int a = 5;
        int b = 4;
        double c = 2.2;
        double d = Double.MAX_VALUE;

        System.out.println("a + b");
        System.out.println(a + b);

        System.out.println("a - b");
        System.out.println(a - b);

        System.out.println("a * b");
        System.out.println(a * b);

        System.out.println("a / b");
        System.out.println(a / b);

        System.out.println("a + c");
        System.out.println(a + c);

        System.out.println("a - c");
        System.out.println(a - c);

        System.out.println("a * c");
        System.out.println(a * c);

        System.out.println("a * c > b");
        System.out.println(a * c > b);

        System.out.println("a <= b");
        System.out.println(a <= b);

        System.out.println("a >= b");
        System.out.println(a >= b);

        System.out.println(a == c * b && c < a);

        System.out.println(a == c * b || c < a);

        System.out.println("d=" + d);

        System.out.println("result=" + (d * 2));
    }
}