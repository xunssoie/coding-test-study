package practice.baekjoon.gold;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Baekjoon_2096_내려가기 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[] a = new int[3];
        int[][] xdp = new int[2][3];
        int[][] ndp = new int[2][3];

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            for (int j = 0; j < 3; j++) {
                a[j] = Integer.parseInt(st.nextToken());
            }

            if (i == 0) {
                for (int j = 0; j < 3; j++) {
                    xdp[0][j] = a[j];
                    ndp[0][j] = a[j];
                }
            } else {
                for (int j = 0; j < 3; j++) {
                    if (j == 0) {
                        xdp[1][0] = Math.max(
                                xdp[0][0],
                                xdp[0][1]
                        ) + a[0];

                        ndp[1][0] = Math.min(
                                ndp[0][0],
                                ndp[0][1]
                        ) + a[0];
                    } else if (j == 1) {
                        xdp[1][1] = Math.max(
                                Math.max(
                                        xdp[0][0],
                                        xdp[0][1]
                                ),
                                xdp[0][2]
                        ) + a[1];

                        ndp[1][1] = Math.min(
                                Math.min(
                                        ndp[0][0],
                                        ndp[0][1]
                                ),
                                ndp[0][2]
                        ) + a[1];
                    } else {
                        xdp[1][2] = Math.max(
                                xdp[0][2],
                                xdp[0][1]
                        ) + a[2];

                        ndp[1][2] = Math.min(
                                ndp[0][2],
                                ndp[0][1]
                        ) + a[2];
                    }
                }
                for(int j = 0; j < 3; j++){
                    xdp[0][j] = xdp[1][j];
                    ndp[0][j] = ndp[1][j];
                }
            }
        }

        int max = Math.max(Math.max(xdp[0][0], xdp[0][1]), xdp[0][2]);
        int min = Math.min(Math.min(ndp[0][0], ndp[0][1]), ndp[0][2]);

        System.out.print(max + " " + min);
    }
}
