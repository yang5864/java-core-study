import java.io.*;
import java.util.*;

public class Solution_1654 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int k = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());

        long[] cables = new long[k];
        long max = 0;

        for (int i = 0; i < k; i++) {
            cables[i] = Long.parseLong(br.readLine());
            if (cables[i] > max) {
                max = cables[i];
            }
        }

        long left = 1; // 자연수이므로 최솟값 1
        long right = max;
        long answer = 0;

        while (left <= right) {
            long mid = (left + right) / 2;
            long count = 0;

            for (long cable : cables) {
                count += (cable / mid);
            }

            if (count >= n) {
                answer = mid;
                left = mid + 1; // 더 긴 길이에서도 가능한지 탐색
            } else {
                right = mid - 1;    // 갯수가 부족하므로 길이를 줄임
            }
        }

        System.out.println(answer);
    }
}
