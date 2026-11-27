import java.io.*;
import java.util.*;

public class Solution_1764 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        HashSet<String> unheard = new HashSet<>();
        for (int i = 0; i < n; i++) {
            String name = br.readLine();
            unheard.add(name);
        }

        ArrayList<String> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            String name = br.readLine();
            if (unheard.contains(name)) {
                result.add(name);
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(result.size()).append("\n");
        Collections.sort(result);
        for (String s : result) {
            sb.append(s).append("\n");
        }

        System.out.print(sb);
    }
}
