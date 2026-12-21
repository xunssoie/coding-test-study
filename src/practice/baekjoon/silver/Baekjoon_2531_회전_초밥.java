package practice.baekjoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.StringTokenizer;

public class Baekjoon_2531_회전_초밥 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken()); // 벨트에 놓인 접시의 수
        int d = Integer.parseInt(st.nextToken()); // 초밥의 가짓수
        int k = Integer.parseInt(st.nextToken()); // 연속해서 먹는 접시의 수
        int c = Integer.parseInt(st.nextToken()); // 쿠폰 번호

        int[] sushi = new int[N];
        for(int i = 0; i < N; i++){
            sushi[i] = Integer.parseInt(br.readLine());
        }

        int left = 0; int right = k-1;
        int max = 0;
        while(right < N){
            int count = variables(sushi, left, right, c);

            if(count > max)
                max = count;

            left++; right++;
        }

        int start = left;
        int end = 0;
        for(int i = 0; i < k-1; i++) {
            HashSet<Integer> set = new HashSet<>();
            for(int x = start; x < N; x++){
                set.add(sushi[x]);
            }
            for(int x = 0; x <= end; x++){
                set.add(sushi[x]);
            }

            set.add(c);

            if(set.size() > max){
                max = set.size();
            }

            start++; end++;
        }
        System.out.print(max);
    }

    private static int variables(int[] sushi, int left, int right, int c){
        HashSet<Integer> set = new HashSet<>();
        for(int i = left; i <= right; i++){
            set.add(sushi[i]);
        }
        set.add(c);
        return set.size();
    }
}
