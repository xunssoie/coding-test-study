package practice.baekjoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Baekjoon_27496_발머의_피크_이론 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int L = Integer.parseInt(st.nextToken());

        int[] alcohols = new int[N];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            alcohols[i] = Integer.parseInt(st.nextToken());
        }

        int left = 0; int right = L;
        int sum = 0; int count = 0;

        for(int i = 0; i < right; i++){
            sum += alcohols[i];
            if(sum >= 129 && sum <= 138)
                count++;
        }

        while(right < N){
            sum -= alcohols[left];
            sum += alcohols[right];

            if(sum >= 129 && sum <= 138)
                count++;

            left++; right++;
        }

        System.out.print(count);
    }
}
