import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int N;
    static int[] A;
    static long M;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken()); // 지방의 수
        A = new int[N]; // 지방의 요청 예산 저장

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        M = Integer.parseInt(st.nextToken()); // 국가 총 예산

        long sum = 0;
        for (int i = 0; i < N; i++) {
            sum += A[i];
        }

        if (sum <= M) { // 지방의 요청 예산들이 국가 총 예산을 넘지 못했다면
            int result = Arrays.stream(A).max().getAsInt(); // 가장 큰 예산을 출력
            System.out.println(result);
        } else {
            int result = calculate();
            System.out.println(result);
        }
    }

    private static int calculate() {
        int min = 1;
        int max = Arrays.stream(A).max().getAsInt();
        int[] temp = new int[N];
        int result = 0;
        while (min <= max) {
            int mid = (min + max) / 2;
            temp = A.clone();
            for (int i = 0; i < temp.length; i++) {
                if (temp[i] > mid) {
                    temp[i] = mid;
                }
            }

            long sum = Arrays.stream(temp).sum();
            if (sum <= M) {
                result = mid;
                min = mid + 1;
            } else if (sum > M) { // 조정한 지방 예산이 국가 예산을 초과하면 지방 예산 감소시켜야함.
                max = mid - 1;
            }
        }

        return result;
    }
}