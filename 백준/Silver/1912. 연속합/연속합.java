import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int[] A;
    static long result;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        A = new int[n];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }
        maxSumSearch();
        System.out.println(result);
    }

    private static void maxSumSearch() {
        long beforeSum = A[0];
        result = A[0];

        for (int i = 1; i < n; i++) {
            long sum = Math.max(A[i], beforeSum + A[i]);
            result = Math.max(result, sum);
            beforeSum = sum;
        }
    }
}