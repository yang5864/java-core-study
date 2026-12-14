import java.io.*;
import java.util.*;

public class Solution_31403 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();
        String c = sc.nextLine();

        int aToNum = Integer.parseInt(a);
        int bToNum = Integer.parseInt(b);
        int cToNum = Integer.parseInt(c);

        System.out.println(aToNum + bToNum - cToNum);
        String ab = a + b;
        System.out.println(Integer.parseInt(ab) - cToNum);
    }
}
