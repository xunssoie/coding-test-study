package practice.baekjoon.gold;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

public class Baekjoon_1039_교환 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        String N = st.nextToken();
        int K = Integer.parseInt(st.nextToken());

        Set<String> curSet = new HashSet<>();

        curSet.add(N);

        for(int i = 0; i < K; i++){
            Set<String> nextSet = new HashSet<>();
            for (String item : curSet) {
                List<String> outputs = new ArrayList<>();

                for(int j = 0; j < item.length()-1; j++){
                    for(int k = j+1; k < item.length(); k++){
                        StringBuilder sb = new StringBuilder(item);
                        sb.setCharAt(j, item.charAt(k));
                        sb.setCharAt(k, item.charAt(j));
                        String swapped = sb.toString();

                        if(!swapped.startsWith("0")){
                            outputs.add(swapped);
                        }
                    }
                }
                nextSet.addAll(outputs);
            }
            curSet.clear();
            curSet.addAll(nextSet);
        }

        int max = -1;
        for (String item : curSet) {
            if(item.length() == 1)
                break;

            if(Integer.parseInt(item) > max){
                max = Integer.parseInt(item);
            }
        }

        System.out.print(max);
    }
}
