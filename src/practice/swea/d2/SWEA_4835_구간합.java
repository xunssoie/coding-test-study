package practice.swea.d2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class SWEA_4835_구간합 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        StringBuilder answer = new StringBuilder();
        for(int t = 1; t <= T; t++){
            StringTokenizer st = new StringTokenizer(br.readLine());

            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            int[] nums = new int[N];
            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < N; i++){
                nums[i] = Integer.parseInt(st.nextToken());
            }

            int left = 0;
            int right = M;

            int sum = 0;
            for(int i = 0; i < right; i++){
                sum += nums[i];
            }

            int max = sum; int min = sum;

            while(right < N){
                sum -= nums[left];
                sum += nums[right];

                if(sum > max){
                    max = sum;
                }

                if(sum < min){
                    min = sum;
                }

                left++; right++;
            }
            answer.append("#").append(t).append(" ").append(max - min).append("\n");
        }
        answer.setLength(answer.length()-1);
        System.out.print(answer);
    }
}
