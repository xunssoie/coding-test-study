package practice.baekjoon.gold;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Baekjoon_Fly_me_to_the_Alpha_Centauri {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        StringBuilder answer = new StringBuilder();
        for (int t = 0; t < T; t++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            long x = Long.parseLong(st.nextToken());
            long y = Long.parseLong(st.nextToken());

            long d = y - x;

            long n = (long) Math.sqrt(d);

            while (n * n > d)
                n--;

            while ((n + 1) * (n + 1) <= d)
                n++;

            long count;
            if (d == n * n) {
                count = 2 * n - 1;
            } else if (d <= n * n + n) {
                count = 2 * n;
            } else {
                count = 2 * n + 1;
            }

            answer.append(count).append("\n");
        }
        answer.setLength(answer.length() - 1);
        System.out.print(answer);
    }
}
