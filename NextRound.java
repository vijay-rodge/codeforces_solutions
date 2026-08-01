import java.util.*;

public class NextRound {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] score = new int[n];
        for (int i = 0; i < n; i++) {
            score[i] = sc.nextInt();
        }

        int kthScore = score[k - 1];
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (score[i] >= kthScore && score[i] > 0) {
                count++;
            }
        }
        sc.close();

        System.out.println(count);
    }
}