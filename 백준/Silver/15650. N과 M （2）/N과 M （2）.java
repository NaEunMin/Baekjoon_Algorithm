import java.util.Scanner;

public class Main {
    static boolean[] visited;
    static int[] result;
    static int N;
    static int M;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        M = sc.nextInt();
        visited = new boolean[N + 1];
        result = new int[M];
        backTracking(0, 0);
    }

    private static void backTracking(int now, int resultLength) {
        if (M == resultLength) {
            for (int i = 0; i < M; i++) {
                System.out.print(result[i] + " ");
            }
            System.out.println();
            return;
        }
        for (int i = now + 1; i <= N; i++) {
            if (!visited[i]) {
                visited[i] = true;
                result[resultLength] = i;
                backTracking(i, resultLength + 1);
                visited[i] = false;
            }
        }
    }
}