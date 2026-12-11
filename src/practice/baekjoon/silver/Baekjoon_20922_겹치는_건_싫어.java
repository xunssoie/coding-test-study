package practice.baekjoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Baekjoon_20922_겹치는_건_싫어 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[] array = new int[N];
        int[] counts = new int[100001];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            array[i] = Integer.parseInt(st.nextToken());
        }

        int left = 0;
        int right = 1;
        int max = 1;
        counts[array[0]]++;

        while (left < N && right < N) {
            int target = array[right];
            counts[target]++;

            if (counts[target] == K + 1) {
                while (left < N && counts[target] != K) {
                    counts[array[left]]--;
                    left++;
                }
            }

            if (right - left + 1 > max) {
                max = right - left + 1;
            }

            right++;
        }

        System.out.print(max);
    }
}
