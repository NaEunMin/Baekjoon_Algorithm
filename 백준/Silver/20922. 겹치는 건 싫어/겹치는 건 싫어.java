import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken()); // 수열의 크기
        int K = Integer.parseInt(st.nextToken()); // 같은 원소의 중첩 제한 조건

        int[] A = new int[N + 1];
        int[] check = new int[100001];
        int maxLength = 0;
        int maxLengthIndex = 0;

        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        int index = 1;
        while (index <= N) {
            check[A[index]]++;

            while (check[A[index]] > K) {
                maxLengthIndex++;
                check[A[maxLengthIndex]]--;
            }

            maxLength = Math.max(maxLength, index - maxLengthIndex);
            index++;
        }
        System.out.println(maxLength);
    }
}