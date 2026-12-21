package practice.baekjoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Baekjoon_12847_꿀_아르바이트 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] pays = new int[n];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            pays[i] = Integer.parseInt(st.nextToken());
        }

        int left = 0; int right = m;
        long sum = 0;
        for(int i = left; i < right; i++){
            sum += pays[i];
        }

        long max = sum;
        while(right < n){
            sum = sum - pays[left];
            sum = sum + pays[right];

            left++; right++;

            if(sum > max)
                max = sum;
        }
        System.out.print(max);
    }
}
