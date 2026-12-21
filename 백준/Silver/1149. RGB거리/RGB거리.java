import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int N;
    static ColorCost[] colorCost;
    static int[][] dp;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        colorCost = new ColorCost[N];
        dp = new int[N][3];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            int red = Integer.parseInt(st.nextToken());
            int green = Integer.parseInt(st.nextToken());
            int blue = Integer.parseInt(st.nextToken());
            colorCost[i] = new ColorCost(red, green, blue);
        }

        dp[0][0] = colorCost[0].red;
        dp[0][1] = colorCost[0].green;
        dp[0][2] = colorCost[0].blue;

        for (int i = 1; i < N; i++) {
            dp[i][0] = Math.min(dp[i - 1][1], dp[i - 1][2]) + colorCost[i].red;
            dp[i][1] = Math.min(dp[i - 1][0], dp[i - 1][2]) + colorCost[i].green;
            dp[i][2] = Math.min(dp[i - 1][0], dp[i - 1][1]) + colorCost[i].blue;
        }

        int result = Arrays.stream(dp[N - 1]).min().getAsInt();
        System.out.println(result);

    }


    static class ColorCost {
        int red;
        int green;
        int blue;

        ColorCost(int red, int green, int blue) {
            this.red = red;
            this.green = green;
            this.blue = blue;
        }
    }

}