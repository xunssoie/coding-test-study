package practice.baekjoon.gold;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.StringTokenizer;

public class Baekjoon_1208_부분_합_2 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());

        int[] items = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            items[i] = Integer.parseInt(st.nextToken());
        }

        int mid = N / 2;

        List<Integer> leftList = new ArrayList<>();
        leftList.add(0);
        for (int i = 0; i < mid; i++) {
            int len = leftList.size();
            for (int j = 0; j < len; j++) {
                leftList.add(leftList.get(j) + items[i]);
            }
        }

        List<Integer> rightList = new ArrayList<>();
        rightList.add(0);
        for (int i = mid; i < N; i++) {
            int len = rightList.size();
            for (int j = 0; j < len; j++) {
                rightList.add(rightList.get(j) + items[i]);
            }
        }

        HashMap<Integer, Integer> leftMap = new HashMap<>();
        for (int sum : leftList) {
            if (leftMap.containsKey(sum)) {
                leftMap.put(sum, leftMap.get(sum) + 1);
            } else {
                leftMap.put(sum, 1);
            }
        }

        long count = 0;
        for (int sum : rightList) {
            int target = S - sum;
            if (leftMap.containsKey(target)) {
                count += leftMap.get(target);
            }
        }

        if (S == 0) {
            count--;
        }

        System.out.print(count);
    }
}