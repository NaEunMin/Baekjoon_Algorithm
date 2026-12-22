import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(); // 전체 사람의 수
        int a = sc.nextInt(); // 촌수 계산해야하는 서로 다른 두 사람의 번호
        int b = sc.nextInt(); // 촌수 계산해야하는 서로 다른 두 사람의 번호
        int m = sc.nextInt(); // 부모 자식들 간의 관계 개수
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        int[] distance = new int[N + 1];
        boolean[] visited = new boolean[N + 1];
        for (int i = 0; i <= N; i++) {
            list.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            list.get(x).add(y);
            list.get(y).add(x);
        }

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(a);
        visited[a] = true;
        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (int i : list.get(current)) {
                if (!visited[i]) {
                    visited[i] = true;
                    distance[i] = distance[current] + 1;
                    queue.offer(i);
                }
            }
        }

        if (visited[b]) {
            System.out.println(distance[b]);
        } else {
            System.out.println(-1);
        }
    }
}