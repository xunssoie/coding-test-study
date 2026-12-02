package practice.baekjoon.gold;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class Baekjoon_16236_아기_상어 {
    private static final int SHARK = 9;
    private static final int SHARK_MARK = 9;
    private static final int EMPTY = 0;

    private static final int[] DX = {0, 0, -1, 1};
    private static final int[] DY = {-1, 1, 0, 0};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[][] board = new int[N][N];

        int sharkX = -1;
        int sharkY = -1;

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());

                if (board[i][j] == SHARK) {
                    sharkX = i;
                    sharkY = j;
                }
            }
        }

        int sharkSize = 2;
        int eatCount = 0;
        int totalTime = 0;

        List<int[]> candidates;

        do {
            candidates = new ArrayList<>();
            int nearestDist = Integer.MAX_VALUE;

            boolean[][] visited = new boolean[N][N];
            Queue<int[]> queue = new ArrayDeque<>();

            visited[sharkX][sharkY] = true;
            queue.offer(new int[]{sharkX, sharkY, 0});

            while (!queue.isEmpty()) {
                int[] cur = queue.poll();
                int x = cur[0];
                int y = cur[1];
                int dist = cur[2];

                if (dist > nearestDist) {
                    break;
                }

                if (board[x][y] > EMPTY && board[x][y] < sharkSize) {
                    nearestDist = dist;
                    candidates.add(new int[]{x, y, dist});
                    continue;
                }

                for (int d = 0; d < 4; d++) {
                    int nx = x + DX[d];
                    int ny = y + DY[d];

                    if (inRange(nx, ny, N) && !visited[nx][ny] && canPass(board[nx][ny], sharkSize)) {
                        visited[nx][ny] = true;
                        queue.offer(new int[]{nx, ny, dist + 1});
                    }
                }
            }

            candidates.sort(Comparator.comparingInt((int[] fish) -> fish[0]).thenComparingInt(fish -> fish[1]));

            if (!candidates.isEmpty()) {
                int[] target = candidates.get(0);

                board[sharkX][sharkY] = EMPTY;

                sharkX = target[0];
                sharkY = target[1];

                eatCount++;
                sharkSize = getSharkSize(eatCount);
                totalTime += target[2];

                board[sharkX][sharkY] = SHARK_MARK;
            }
        } while (!candidates.isEmpty());

        System.out.print(totalTime);
    }

    private static boolean inRange(int x, int y, int N) {
        return x >= 0 && x < N && y >= 0 && y < N;
    }

    private static boolean canPass(int cell, int sharkSize) {
        return cell >= EMPTY && cell <= sharkSize;
    }

    private static int getSharkSize(int eatCount) {
        if (eatCount <= 1) return 2;
        if (eatCount <= 4) return 3;
        if (eatCount <= 8) return 4;
        if (eatCount <= 13) return 5;
        if (eatCount <= 19) return 6;
        if (eatCount <= 26) return 7;
        if (eatCount <= 34) return 8;
        if (eatCount <= 42) return 9;
        return 10;
    }
}
