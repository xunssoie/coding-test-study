package practice.baekjoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Baekjoon_2559_수열 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[] tems = new int[N];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            tems[i] = Integer.parseInt(st.nextToken());
        }

        int sum = 0;
        for(int i = 0; i < K; i++){
            sum += tems[i];
        }

        int max = sum;
        int i = 0; int j = K-1;
        while(j < N-1){
            sum -= tems[i++];
            sum += tems[++j];

            if(sum > max){
                max = sum;
            }
        }

        System.out.print(max);
    }
}
