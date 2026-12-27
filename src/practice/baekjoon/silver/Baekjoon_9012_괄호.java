package practice.baekjoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class Baekjoon_9012_괄호 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        StringBuilder answer = new StringBuilder();
        for(int t = 0; t < T; t++){
            String input = br.readLine();

            Stack<Character> stack = new Stack<>();

            boolean flag = true;
            for(int i = 0; i < input.length(); i++){
                if(input.charAt(i) == '('){
                    stack.push(input.charAt(i));
                }else{
                    if(stack.isEmpty()){
                        flag = false;
                        break;
                    }else{
                        stack.pop();
                    }
                }
            }

            if(flag && stack.isEmpty()){
                answer.append("YES").append("\n");
            }else{
                answer.append("NO").append("\n");
            }
        }
        answer.setLength(answer.length()-1);
        System.out.print(answer);
    }
}
