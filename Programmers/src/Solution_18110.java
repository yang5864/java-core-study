import java.io.*;
import java.util.*;

public class Solution_18110 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        if (n == 0) {
            System.out.println(0);
        } else {
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(br.readLine());
            }

            Arrays.sort(arr);

            int cut = (int) Math.round(n * 0.15);

            double sum = 0;
            for (int i = cut; i < n - cut; i++) {
                sum += arr[i];
            }

            int avg = (int) Math.round(sum / (n - 2 * cut));

            System.out.println(avg);
        }
    }
}
