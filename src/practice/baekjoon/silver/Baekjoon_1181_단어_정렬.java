package practice.baekjoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Baekjoon_1181_단어_정렬 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());
        Set<String> set = new HashSet<>();
        for(int i = 0; i < T; i++){
            set.add(br.readLine());
        }

        List<String> list = new ArrayList<>(set);

        list.sort(Comparator.comparing(String::length).thenComparing(String::compareTo));

        StringBuilder answer = new StringBuilder();
        for (String s : list) {
            answer.append(s).append("\n");
        }
        answer.setLength(answer.length() - 1);
        System.out.print(answer);
    }
}
