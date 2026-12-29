package practice.baekjoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

public class Baekjoon_1764_듣보잡 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        Set<String> set = new HashSet<>();
        for(int i = 0; i < N; i++){
            set.add(br.readLine());
        }

        List<String> list = new ArrayList<>();
        for(int i = 0; i < M; i++){
            String name = br.readLine();
            if(set.contains(name)){
                list.add(name);
            }
        }
        list.sort(String::compareTo);

        StringBuilder answer = new StringBuilder();
        answer.append(list.size()).append("\n");

        for (String s : list) {
            answer.append(s).append("\n");
        }

        answer.setLength(answer.length()-1);
        System.out.print(answer);
    }
}
