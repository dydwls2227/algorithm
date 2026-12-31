import java.util.Scanner;
public class Main {
    static boolean[][] visited;
    static int[][] grid;
    static int n;
    static int m;
    static int[] dx = {1,0};
    static int[] dy = {0,1};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();

        grid = new int[n][m];
        visited = new boolean[n][m];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();

        dfs(0,0);

        if(visited[n-1][m-1]){
            System.out.println("1");
        }else {
            System.out.println("0");
        }
    }

    static void dfs(int r, int c){
            visited[r][c] = true;
            for(int i = 0; i < 2; i++){
                int newR = r + dx[i];
                int newC = c + dy[i];
                if(newR >= 0 && newR < n && newC >= 0 && newC < m && !visited[newR][newC] && grid[newR][newC] == 1){
                    dfs(newR, newC);
                }
            }

    }

}

