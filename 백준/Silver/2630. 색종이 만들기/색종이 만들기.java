import java.util.Scanner;

public class Main {
    static int[][] A;
    static int white;
    static int blue;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        A = new int[N][N];
        white = 0;
        blue = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        executeColorPaper(0, 0, N);
        System.out.println(white);
        System.out.println(blue);
    }

    private static void executeColorPaper(int x, int y, int size) {
        int color = A[x][y];
        boolean same = checkColor(x, y, size);
        if (same) {
            if (color == 0) white++;
            else blue++;
        } else {
            size /= 2;
            executeColorPaper(x, y, size);
            executeColorPaper(x + size, y, size);
            executeColorPaper(x, y + size, size);
            executeColorPaper(x + size, y + size, size);
        }
    }

    private static boolean checkColor(int x, int y, int size) {
        int color = A[x][y];
        for (int i = x; i < x + size; i++) {
            for (int j = y; j < y + size; j++) {
                if (A[i][j] != color) {
                    return false;
                }
            }
        }
        return true;
    }
}