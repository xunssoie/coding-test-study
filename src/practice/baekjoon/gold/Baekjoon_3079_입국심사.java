package practice.baekjoon.gold;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Baekjoon_3079_입국심사 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] times = new int[N];

        for(int i = 0; i < N; i++){
            int time = Integer.parseInt(br.readLine());
            times[i] = time;
        }

        int m = Integer.MIN_VALUE;
        for(int i = 0; i < N; i++){
            if(times[i] > m)
                m = times[i];
        }

        long max = (long) m * M;
        long min = 0;

        long answer = max;

        while(min <= max){
            long mid = (min + max)/2;

            if(canPass(times, mid, M)){
                answer = mid;
                max = mid-1;
            }else{
                min = mid+1;
            }
        }
        System.out.print(answer);
    }

    private static boolean canPass(int[] times, long mid, int M){
        long sum = 0;

        for(int i = 0; i < times.length; i++){
            sum += mid / times[i];
            if(sum >= M)
                return true;
        }

        return M <= sum;
    }
}
