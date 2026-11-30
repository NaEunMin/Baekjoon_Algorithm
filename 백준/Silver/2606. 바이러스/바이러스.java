import java.util.*;

public class Main {
    static boolean[] visited;
    static ArrayList<ArrayList<Integer>> A;
    static int virus = 0; // 감염된 컴퓨터 수

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(); // 컴퓨터 수
        int M = sc.nextInt(); // 연결된 컴퓨터 쌍 수
        visited = new boolean[N + 1];
        A = new ArrayList<>();
        for (int i = 0; i <= N; i++) {
            A.add(new ArrayList<>());
        }

        for (int i = 0; i < M; i++) {
            int start = sc.nextInt();
            int next = sc.nextInt();
            A.get(start).add(next);
            A.get(next).add(start);
        }

        BFS();
        System.out.println(virus - 1);
    }

    private static void BFS() {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(1);
        while (!queue.isEmpty()) {
            int current = queue.poll();
            if (!visited[current]) {
                visited[current] = true;
                virus++;
                for (int i : A.get(current)) {
                    queue.offer(i);
                }
            }
        }
    }
}