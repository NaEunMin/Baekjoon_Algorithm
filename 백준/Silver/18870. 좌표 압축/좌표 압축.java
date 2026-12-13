import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.StringTokenizer;

public class Main {
    static long[] tmp; // 오름차순 수열 저장 배열
    static long[] arr; // 문제의 입력 순서를 보장한 수열 저장 배열
    static HashMap<Long, Long> A; // 각 좌표의 압축 값을 저장하는 HashMap
    static long[] result;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        arr = new long[N];
        result = new long[N];
        A = new HashMap<>();

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Long.parseLong(st.nextToken());
        }

        for (int i = 0; i < N; i++) {
            A.put(arr[i], 0L);
        }

        tmp = arr.clone();
        Arrays.sort(tmp);
        result[0] = 0; // 오름차순 정렬을 했으니 첫 수는 좌표압축 시 0일 것이다.
        A.put(tmp[0], 0L);
        calculate();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++) {
            sb.append(A.get(arr[i])).append(" ");
        }
        System.out.println(sb);
    }

    private static void calculate() {
        for (int i = 1; i < tmp.length; i++) {
            if (tmp[i] == tmp[i - 1]) { // 이전 좌표와 현재 좌표가 같다면 result를 재사용할 수 있다.
                result[i] = result[i - 1];
                // HashMap에 넣지 않아도 된다. 어차피 좌표압축 결과가 같기 때문이다.
            } else { // 현재 좌표가 이전 좌표보다 큰 경우
                result[i] = result[i - 1] + 1; // 사전에 오름차순 정렬을 해두었기 때문에 1을 더해주면 된다.
                A.put(tmp[i], result[i]); // 좌표가 달라졌기 때문에 HashMap에 저장한다.
            }
        }
    }
}