package practice.baekjoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Baekjoon_24499_blobyum {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[] pies = new int[N];
        st = new StringTokenizer(br.readLine());

        for(int i = 0; i < N; i++){
            pies[i] = Integer.parseInt(st.nextToken());
        }

        int left = 0; int right = K;
        long sum = 0;
        for(int i = 0; i < right; i++){
            sum += pies[i];
        }

        long max = sum;
        while(right < N){
            sum -= pies[left];
            sum += pies[right];

            left++; right++;

            if(sum > max)
                max = sum;
        }

        for(int i = 0; i < K-1; i++){
            sum -= pies[left];
            sum += pies[right % K];

            left++; right++;

            if(sum > max)
                max = sum;
        }

        System.out.print(max);
    }
}
