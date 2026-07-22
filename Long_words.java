import java.util.Scanner;

public class Long_words {
    public static void Long_Words(String s) {
        if (s.length() > 10) {
            System.out.println(s.charAt(0) + String.valueOf(s.length() - 2) + s.charAt(s.length() - 1));
        } else {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        Scanner SC = new Scanner(System.in);
        String s = SC.next();
        Long_Words(s);
    SC.close();
    }
}
