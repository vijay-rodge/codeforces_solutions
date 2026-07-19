import java.util.Scanner;
public class Watermelon {
    public static void watermelon(int n) {
        if (n > 2 && n % 2 == 0) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        watermelon(n);
        sc.close();
    }
}
