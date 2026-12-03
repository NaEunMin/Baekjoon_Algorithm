import java.util.Scanner;

public class Main {
    static int count;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        for (int i = 0; i < T; i++) {
            int n = sc.nextInt();
            count = 0;
            backTracking(n, 0);
            System.out.println(count);
        }
    }

    private static void backTracking(int n, int sum) {
        if (n == sum) {
            count++;
            return;
        }
        if (n < sum) {
            return;
        }
        for (int i = 1; i <= 3; i++) {
            backTracking(n, sum + i);
        }
    }
}