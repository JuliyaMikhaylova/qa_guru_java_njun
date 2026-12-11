package mail.njun;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        int a = 5;
        int b = 4;
        double c = 2.2;
        double d = Double.MAX_VALUE;
        System.out.println( "a + b");
        System.out.println( a + b);
        System.out.println( "a - b");
        System.out.println( a - b);
        System.out.println( "a * b");
        System.out.println( a * b);
        System.out.println( "a + c");
        System.out.println( a + c);
        System.out.println( "a - c");
        System.out.println( a - b);
        System.out.println( "a * c");
        System.out.println( a * c);
        System.out.println( a * c > b);
        System.out.println( a == c * b && c < a);
        System.out.println( a == c * b || c < a);
        System.out.println( "d="+ d);
        System.out.println( "result="+ (d+10));
    }
}