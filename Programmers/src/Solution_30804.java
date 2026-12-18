import java.io.*;
import java.util.*;

public class Solution_30804 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] fruits = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            fruits[i] = Integer.parseInt(st.nextToken());
        }

        int[] count = new int[10];  // 과일 종류 1~9의 개수 저장하는 배열
        int left = 0;
        int kinds = 0;              // 현재 윈도우 내 과일 종류의 갯수
        int maxLen = 0;             // 최대 길이

        for (int right = 0; right < n; right++) {
            if (count[fruits[right]] == 0) {
                kinds++;
            }
            count[fruits[right]]++;

            // 과일 종류가 2개 초과시, left를 이동해서 2개 이하로 줄이기
            while (kinds > 2) {
                count[fruits[left]]--;
                if (count[fruits[left]] == 0) {
                    kinds--;
                }
                left++;
            }

            // 현재 구간의 길이로 최댓값 갱신
            maxLen = Math.max(maxLen, right - left + 1);
        }

        System.out.println(maxLen);
    }
}
