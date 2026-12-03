import java.util.Scanner;

public class Main {
    static int N;
    static int M;
    static int[] result;
    static boolean[] visited;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        M = sc.nextInt();
        result = new int[M];
        visited = new boolean[N + 1];
        backTracking(0, 0);
    }

    private static void backTracking(int n, int length) {
        if (length == M) {
            for (int i = 0; i < M; i++) {
                System.out.print(result[i] + " ");
            }
            System.out.println();
            return;
        }
        for (int i = 1; i <= N; i++) {
            if (!visited[i]) {
                result[length] = i;
                visited[i] = true;
                backTracking(n + 1, length + 1);
                visited[i] = false;
            }
        }
    }
}