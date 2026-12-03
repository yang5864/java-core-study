import java.io.*;
import java.util.*;

public class Solution_1697 {
    static final int MAX = 100000;

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        System.out.println(bfs(n, k));
    }

    private static int bfs(int start, int target) {
        // 이미 수빈이가 앞질러 있으면 추적하는 방법은 (순간이동 못쓰고) 뒤로 -1씩 이동하는 방법 뿐
        if (start >= target) {
            return start - target;
        }

        int[] dist = new int[MAX + 1];
        Arrays.fill(dist, -1);

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start);
        dist[start] = 0;

        while (!queue.isEmpty()) {
            int cur = queue.poll();

            // target 도착했으면 리턴
            if (cur == target) {
                return dist[cur];
            }

            // 앞으로 한칸, 뒤로 한칸, 순간이동
            int[] nextPosition = {cur + 1, cur - 1, cur * 2};

            for (int next : nextPosition) {
                // 범위 체크 && 방문 여부 체크
                if (next >= 0 && next <= MAX && dist[next] == -1) {
                    dist[next] = dist[cur] + 1;
                    queue.offer(next);
                }
            }
        }

        return -1;
    }
}
