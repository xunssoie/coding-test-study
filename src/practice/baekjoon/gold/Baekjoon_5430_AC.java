package practice.baekjoon.gold;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Baekjoon_5430_AC {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        StringBuilder answer = new StringBuilder();
        for (int t = 1; t <= T; t++) {
            String p = br.readLine();

            int n = Integer.parseInt(br.readLine());

            String input = br.readLine();
            String array = input.substring(input.indexOf('[') + 1, input.indexOf(']'));

            StringTokenizer st = new StringTokenizer(array, ",");

            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = Integer.parseInt(st.nextToken());
            }

            boolean frontDelete = true;
            boolean needReverse = false;

            int fdc = 0;
            int bdc = 0;

            for (int i = 0; i < p.length(); i++) {
                char operation = p.charAt(i);

                if (operation == 'R') {
                    needReverse = !needReverse;
                    frontDelete = !frontDelete;
                } else {
                    if (frontDelete) {
                        fdc++;
                    } else {
                        bdc++;
                    }
                }
            }

            if (fdc + bdc > n) {
                answer.append("error").append("\n");
            } else if (fdc + bdc == n) {
                answer.append("[]").append("\n");
            } else {
                answer.append("[");
                if (needReverse){
                    for(int i = nums.length - bdc -1; i >= fdc; i--){
                        answer.append(nums[i]).append(",");
                    }
                }else{
                    for(int i = fdc; i <= nums.length - bdc -1; i++){
                        answer.append(nums[i]).append(",");
                    }
                }
                answer.setLength(answer.length() - 1);
                answer.append("]");
                answer.append("\n");
            }
        }
        answer.setLength(answer.length() - 1);
        System.out.print(answer);
    }
}
