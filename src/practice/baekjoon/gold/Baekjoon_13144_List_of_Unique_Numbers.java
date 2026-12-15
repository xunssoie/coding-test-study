package practice.baekjoon.gold;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Baekjoon_13144_List_of_Unique_Numbers {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[] a = new int[N];
        int[] count = new int[100001];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            a[i] = Integer.parseInt(st.nextToken());
        }

        int left = 0;
        int right = 0;
        long total = 0;

        while(left < N && right < N){
            int item = a[right];

            if(count[item] == 0){
                count[item]++;
                right++;
            }else{
                total += right - left;
                count[a[left]]--;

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
