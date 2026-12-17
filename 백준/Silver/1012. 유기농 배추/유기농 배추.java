import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int[][] A;
    static int[] dx = {1, -1, 0, 0}; // 동 -> 서 -> 남 -> 북 순서로 이동할 것이다.
    static int[] dy = {0, 0, 1, -1}; // 동 -> 서 -> 남 -> 북 순서로 이동할 것이다.
    static int count;
    static int M;
    static int N;
    static int K;
    static boolean[][] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(st.nextToken()); // 테스트 케이스의 개수

        for (int i = 0; i < T; i++) {
            count = 0;
            st = new StringTokenizer(br.readLine());
            M = Integer.parseInt(st.nextToken()); // 배추밭 가로 길이
            N = Integer.parseInt(st.nextToken()); // 배추밭 세로 길이
            K = Integer.parseInt(st.nextToken()); // 배추밭의 배추가 심어진 위치의 개수

            A = new int[N][M]; // 배추밭
            visited = new boolean[N][M]; // 방문여부확인

            for (int j = 0; j < K; j++) { // 좌표 입력, 배추가 심어진 위치이므로 1을 저장
                st = new StringTokenizer(br.readLine());
                int X = Integer.parseInt(st.nextToken());
                int Y = Integer.parseInt(st.nextToken());
                A[Y][X] = 1;
            }

            for (int y = 0; y < N; y++) {
                for (int x = 0; x < M; x++) {
                    if (A[y][x] == 1 && !visited[y][x]) {
                        searchField(x, y);
                        count++;
                    }
                }
            }

            sb.append(count).append("\n");
        }
        System.out.println(sb);
    }

    private static void searchField(int x, int y) {
        if (x < 0 || x >= M || y < 0 || y >= N) { // 배추밭의 탐색범위를 넘어서면 return
            return;
        }

        if (visited[y][x]) { // 이미 방문했다면 return
            return;
        }

        if (A[y][x] == 0) { // 배추 안심어져있으면 return
            visited[y][x] = true;
            return;
        }

        visited[y][x] = true;
        for (int i = 0; i < 4; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];
            searchField(nx, ny);
        }

    }
}