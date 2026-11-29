package practice.baekjoon.gold;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Baekjoon_2470_두_용액 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[] a = new int[N];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            a[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(a);

        int left = 0;
        int right = N-1;

        int leftIdx = left;
        int rightIdx = right;
        int min = Integer.MAX_VALUE;

        while(left < right){
            int sum = a[left] + a[right];

            if(Math.abs(sum) < min){
                min = Math.abs(sum);
                leftIdx = left;
                rightIdx = right;
            }

            if(sum > 0){
                right--;
            }else if(sum == 0){
                leftIdx = left;
                rightIdx = right;
                break;
            }else{
                left++;
            }
        }

        System.out.print(a[leftIdx] + " " + a[rightIdx]);
    }
}
