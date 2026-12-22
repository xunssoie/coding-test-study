package practice.baekjoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;

public class Baekjoon_1427_소트인사이드 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String input = br.readLine();

        Integer[] a = new Integer[input.length()];
        for(int i = 0; i < input.length(); i++){
            a[i] = Integer.parseInt(String.valueOf(input.charAt(i)));
        }

        Arrays.sort(a, Collections.reverseOrder());

        for (int i : a) {
            System.out.print(i);
        }
    }
}
