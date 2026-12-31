import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    static int[] dx = {-1,1,0,0};
    static int[] dy = {0,0,-1,1};
    static int groups = 0;
    static int count = 0;
    static int n;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int[][] grid = new int[n][n];
        boolean[][] visited = new boolean[n][n];
        ArrayList<Integer> counts = new ArrayList<>();
        
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==1 && !visited[i][j]){
                    groups++;
                    count = 0;
                    dfs(i,j,grid,visited);
                    counts.add(count);
                }
            }
        }

        Collections.sort(counts);
        
        StringBuilder sb = new StringBuilder();
        
        sb.append(groups).append("\n");
        
        for(int i=0; i<counts.size(); i++){
            sb.append(counts.get(i)).append("\n");
        }

        System.out.println(sb);
    }

    static void dfs(int r, int c, int[][] grid, boolean[][] visited){
        visited[r][c] = true;
        count++;

        for(int i=0; i<4; i++){
            int newR = r+dx[i];
            int newC = c+dy[i];

            if(newR>=0 && newR<n && newC>=0 && newC<n && grid[newR][newC]==1 && !visited[newR][newC]){
                dfs(newR,newC,grid,visited);
            }
        }
    }
}