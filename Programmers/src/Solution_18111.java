import java.io.*;
import java.util.*;

public class Solution_18111 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        int[][] ground = new int[n][m];
        int minH = 256;
        int maxH = 0;

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                ground[i][j] = Integer.parseInt(st.nextToken());
                minH = Math.min(minH, ground[i][j]);
                maxH = Math.max(maxH, ground[i][j]);
            }
        }

        int minTime = Integer.MAX_VALUE;
        int bestHeight = 0;

        // 가능한 모든 높이(minH ~ maxH)에 대해 완전 탐색
        for (int h = minH; h <= maxH; h++) {
            int remove = 0; // 제거할 블록 수 (2초 소요)
            int add = 0;    // 추가할 블록 수 (1초 소요)

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    int diff = ground[i][j] - h;
                    if (diff > 0) {
                        remove += diff;
                    } else if (diff < 0) {
                        add -= diff;    // diff가 음수이므로 빼줌
                    }
                }
            }

            // b + 제거한 블록 갯수가 추가할 블록 갯수 이상이어야 가능
            if (b + remove >= add) {
                int time = 2 * remove + add;
                // 시간 같으면 더 높은 땅을 골라야 하므로 =도 붙여줌
                if (time <= minTime) {
                    minTime = time;
                    bestHeight = h;
                }
            }
        }

        System.out.println(minTime + " " + bestHeight);
    }
}
