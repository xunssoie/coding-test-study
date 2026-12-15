package practice.baekjoon.gold;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Baekjoon_13144_List_of_Unique_Numbers {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[] list = new int[N];
        int[] count = new int[100001];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            list[i] = Integer.parseInt(st.nextToken());
        }

        int left = 0; int right = 0;
        long total = 0;

        while(left < N && right < N){
            int cur = list[right];

            if(count[cur] == 0){
                count[cur]++;
                right++;
            }else{
                total += right - left;
                count[list[left]]--;

                left++;
            }
        }

        if(left != N && right == N){
            int gap = right - left;

            for(int i = gap; i > 0; i--){
                total += i;
            }
        }

        System.out.print(total);
    }
}
