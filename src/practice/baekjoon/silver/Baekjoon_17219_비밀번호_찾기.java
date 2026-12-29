package practice.baekjoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Baekjoon_17219_비밀번호_찾기 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        Map<String, String> map = new HashMap<>();
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());

            String site = st.nextToken();
            String pwd = st.nextToken();

            map.put(site, pwd);
        }

        StringBuilder answer = new StringBuilder();
        for(int i = 0; i < M; i++){
            String input = br.readLine();

            answer.append(map.get(input)).append("\n");
        }
        answer.setLength(answer.length() - 1);
        System.out.print(answer);
    }
}
