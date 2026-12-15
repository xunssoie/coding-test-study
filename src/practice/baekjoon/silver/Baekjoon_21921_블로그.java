package practice.baekjoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Baekjoon_21921_블로그 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int X = Integer.parseInt(st.nextToken());

        int[] list = new int[N];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            list[i] = Integer.parseInt(st.nextToken());
        }

        int left = 0; int right = left + X - 1;
        int sum = 0;

        for(int i = left; i <= right; i++){
            sum += list[i];
        }
        int max = sum;
        int count = 1;

        while(right < N-1){
            sum -= list[left];
            left++;

            right++;
            sum += list[right];

            if(sum >= max){
                if(sum == max){
                    count++;
                }else{
                    max = sum;
                    count = 1;
                }
            }
        }

        if(max == 0){
            System.out.print("SAD");
        }else{
            System.out.println(max);
            System.out.print(count);
        }
    }
}
