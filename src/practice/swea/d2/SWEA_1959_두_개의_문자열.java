package practice.swea.d2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class SWEA_1959_두_개의_문자열 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        StringBuilder answer = new StringBuilder();
        for(int t = 1; t <= T; t++){
            StringTokenizer st = new StringTokenizer(br.readLine());

            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            int[] n = new int[N];
            int[] m = new int[M];

            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < N; i++){
                n[i] = Integer.parseInt(st.nextToken());
            }

            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < M; i++){
                m[i] = Integer.parseInt(st.nextToken());
            }

            int max = Integer.MIN_VALUE;
            if(N < M){
                for(int i = 0; i < M - N + 1; i++){
                    int sum = 0;
                    for(int j = 0; j < N; j++){
                        sum += n[j] * m[i+j];
                    }

                    if(sum > max){
                        max = sum;
                    }
                }
            }else{
                for(int i = 0; i < N - M + 1; i++){
                    int sum = 0;
                    for(int j = 0; j < M; j++){
                        sum += m[j] * n[i+j];
                    }

                    if(sum > max){
                        max = sum;
                    }
                }
            }
            answer.append("#").append(t).append(" ").append(max).append("\n");
        }
        answer.setLength(answer.length()-1);
        System.out.print(answer);
    }
}
