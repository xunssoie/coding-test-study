package practice.swea.d4;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class SWEA_1218_괄호_짝짓기 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringBuilder answer = new StringBuilder();
        for(int t = 1; t <= 10; t++){
            int N = Integer.parseInt(br.readLine());

            String input = br.readLine();

            Stack<String> stack = new Stack<>();

            boolean flag = true;
            for(int i = 0; i < N; i++){
                char c = input.charAt(i);

                if(c == '(' || c == '[' || c == '{' || c == '<'){
                    stack.push(String.valueOf(c));
                }else{
                    if(stack.isEmpty()){
                        flag = false;
                        break;
                    }

                    String top = stack.pop();

                    if(top.equals("(") && c != ')'){
                        flag = false;
                        break;
                    }else if(top.equals("[") && c != ']'){
                        flag = false;
                        break;
                    }else if(top.equals("{") && c != '}'){
                        flag = false;
                        break;
                    }else if(top.equals("<") && c != '>'){
                        flag = false;
                        break;
                    }
                }
            }

            if(!stack.isEmpty() || !flag){
                answer.append("#").append(t).append(" ").append(0).append("\n");
            }else{
                answer.append("#").append(t).append(" ").append(1).append("\n");
            }
        }
        answer.setLength(answer.length()-1);
        System.out.print(answer);
    }
}
