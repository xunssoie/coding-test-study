//package practice.baekjoon.silver;
//
//import java.io.BufferedReader;
//import java.io.InputStreamReader;
//import java.util.ArrayList;
//import java.util.HashSet;
//import java.util.List;
//import java.util.Set;
//import java.util.StringTokenizer;
//
//public class Baekjoon_1764_듣보잡 {
//    public static void main(String[] args) throws Exception {
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//        StringTokenizer st = new StringTokenizer(br.readLine());
//
//        int N = Integer.parseInt(st.nextToken());
//        int M = Integer.parseInt(st.nextToken());
//
//        List<String> list = new ArrayList<>();
//        for(int i = 0; i < N; i++){
//            list.add(br.readLine());
//        }
//
//        Set<String> answer = new HashSet<>();
//        for(int i = 0; i < M; i++){
//            String name = br.readLine();
//            if(list.contains(name)){
//                answer.add(name);
//            }
//        }
//
//        answer.sort(String::compareTo);
//        System.out.println(answer.size());
//
//        StringBuilder sb = new StringBuilder();
//        sb.append(answer.size()).append("\n");
//        for (String s : answer) {
//            sb.append(s).append("\n");
//        }
//        sb.setLength(sb.length()-1);
//        System.out.print(sb);
//    }
//}
