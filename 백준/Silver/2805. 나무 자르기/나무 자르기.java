import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        long M = Long.parseLong(st.nextToken());
        st = new StringTokenizer(br.readLine());
        long[] A = new long[N];

        for (int i = 0; i < N; i++) {
            A[i] = Long.parseLong(st.nextToken());
        }

        Arrays.sort(A);

        long last = A[A.length - 1];
        long first = 0;
        long answer = 0;
        while (first <= last) {
            long sum = 0;
            long mid = (first + last) / 2;
            for (int i = 0; i < N; i++) {
                /*
                    나무를 자를 수 있는 상황은 지정한 높이보다 나무가 커야하는 상황 뿐이다.
                    이 상황에서만 자른 나무의 길이를 더해준다.
                 */
                if (A[i] > mid) {
                    long cut = A[i] - mid;
                    sum += cut;
                }
            }
            /*
                자른 나무 길이의 합이 M보다 크다면 길이가 부족함을 알 수 있다.
                최대값 H를 구하기 위해 H를 올려야한다.
             */
            if (sum > M) {
                answer = mid; // mid 높이에서도 나무를 구할 수 있었다.
                first = mid + 1;
            } else if (sum < M) {
                last = mid - 1; // M보다 길이가 부족하니 길이를 낮춘다.
            } else {
                answer = mid; // M만큼 얻었다.
                break;
            }
        }
        System.out.println(answer);
    }
}