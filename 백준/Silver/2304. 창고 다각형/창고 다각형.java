import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int[] storage = new int[1001];
        int maxHeight = 0;
        int maxIndex = 0;

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            int L = Integer.parseInt(st.nextToken());
            int H = Integer.parseInt(st.nextToken());

            storage[L] = H;

            if (maxHeight < H) {
                maxHeight = H;
                maxIndex = L;
            }
        }

        int currentHeight = 0;
        int area = 0;
        for (int i = 0; i < maxIndex; i++) {
            currentHeight = Math.max(storage[i], currentHeight);
            area += currentHeight;
        }

        currentHeight = 0;
        for (int i = 1000; i > maxIndex; i--) {
            currentHeight = Math.max(storage[i], currentHeight);
            area += currentHeight;
        }

        area += maxHeight;
        System.out.println(area);

    }
}