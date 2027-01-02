import java.util.Scanner;
/*
각 집 높이 1~100
안전영역 = 잠기지 않은 집들끼리 상하좌우로 인접해있는 경우
-> 덩어리 하나가 안전영역 1개

안전영역의 수가 최대가 될때의 K와 그때의 안전 영역의 수

*/
public class Main {
    static boolean[][] visited;
    static int maxK = 0;
    static int[] dx = {-1,1,0,0};
    static int[] dy = {0,0,-1,1};
    static int maxGroups =0;
    static int thatK =1;
    static int n;
    static int m;
    static int[][] grid;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        grid = new int[n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                int k = sc.nextInt();
                grid[i][j] = k;
                if(k>maxK){
                    maxK=k;
                }
            }
        }


        for(int k=1; k<=maxK; k++){
            visited = new boolean[n][m];
            int groups = 0;
            for(int i=0; i<n; i++){
                for(int j=0; j<m; j++){
                    if(!visited[i][j] && grid[i][j]>k){
                        groups++;
                        dfs(i,j,k);
                    }
                }
            }
            if(groups>maxGroups){
                maxGroups = groups;
                thatK = k;
            }
        }


        StringBuilder sb = new StringBuilder();
        sb.append(thatK).append(" ").append(maxGroups);
        System.out.println(sb);
    }

    static void dfs(int r, int c, int k){

        visited[r][c] = true;

        for(int i=0; i<4; i++){
            int newR = r+dx[i];
            int newC = c+dy[i];

            if(newR >=0 && newR<n && newC>=0 && newC<m && !visited[newR][newC] && grid[newR][newC]>k){
                dfs(newR,newC,k);
            }
        }
    }
}