package practice.baekjoon.gold;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Baekjoon_2206_벽_부수고_이동하기 {

    static int[] dx = {0, 0, -1, 1};
    static int[] dy = {-1, +1, 0, 0};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[][] maze = new int[N][M];
        boolean[][][] visited = new boolean[N][M][2];

        for(int i = 0; i < N; i++){
            String row = br.readLine();
            for(int j = 0; j < M; j++){
                maze[i][j] = Integer.parseInt(String.valueOf(row.charAt(j)));
            }
        }

        int answer = -1;

        Queue<int[]> queue = new ArrayDeque<>();

        visited[0][0][1] = true;
        queue.offer(new int[]{0, 0, 1, 1});

        while(!queue.isEmpty()){
            int[] cur = queue.poll();

            int cx = cur[0];
            int cy = cur[1];
            int len = cur[2];
            int chance = cur[3]; // 0이면 X, 1이면 O

            if(cx == N-1 && cy == M-1){
                answer = len;
                break;
            }

            for(int i = 0; i < 4; i++){
                int nx = cx + dx[i];
                int ny = cy + dy[i];

                if(inRange(nx, ny, N, M) && !visited[nx][ny][chance]){
                    if(maze[nx][ny] == 0){
                        visited[nx][ny][chance] = true;
                        queue.offer(new int[]{nx, ny, len+1, chance});
                        continue;
                    }

                    if(maze[nx][ny] == 1 && chance == 1){
                        visited[nx][ny][0] = true;
                        queue.offer(new int[]{nx, ny, len+1, 0});
                    }
                }
            }
        }

        System.out.print(answer);
    }

    private static boolean inRange(int x, int y, int N, int M){
        return x >= 0 && x < N && y >= 0 && y < M;
    }
}
