package practice.baekjoon.gold;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class Baekjoon_10026_적록색약 {
    static int N;
    static final int[] dx = {0, 0, -1, 1};
    static final int[] dy = {-1, 1, 0, 0};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());

        char[][] paint = new char[N][N];
        for (int i = 0; i < N; i++) {
            paint[i] = br.readLine().toCharArray();
        }

        int a = countRegions(paint);

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (paint[i][j] == 'G')
                    paint[i][j] = 'R';
            }
        }

        int b = countRegions(paint);

        System.out.print(a + " " + b);
    }

    private static int countRegions(char[][] paint) {
        boolean[][] visited = new boolean[N][N];
        int count = 0;

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (visited[i][j])
                    continue;

                dfs(paint, visited, i, j);
                count++;
            }
        }
        return count;
    }

    private static void dfs(char[][] paint, boolean[][] visited, int x, int y) {
        Stack<int[]> stack = new Stack<>();

        visited[x][y] = true;
        stack.push(new int[]{x, y});

        while (!stack.isEmpty()) {
            int[] cur = stack.pop();

            for (int d = 0; d < 4; d++) {
                int nx = cur[0] + dx[d];
                int ny = cur[1] + dy[d];

                if (inRange(nx, ny) && !visited[nx][ny] && paint[nx][ny] == paint[cur[0]][cur[1]]) {
                    visited[nx][ny] = true;
                    stack.push(new int[]{nx, ny});
                }
            }
        }
    }

    private static boolean inRange(int x, int y) {
        return x >= 0 && x < N && y >= 0 && y < N;
    }
}
