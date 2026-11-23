import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    static int[] bomb1x = {-1,-2,1,2};
    static int[] bomb1y = {0,0,0,0};
    static int[] bomb2x = {-1,1,0,0};
    static int[] bomb2y = {0,0,-1,1};
    static int[] bomb3x = {-1,-1,1,1};
    static int[] bomb3y = {-1,1,-1,1};

    static boolean[][] visited;

    static int n;
    static ArrayList<int[]> arr = new ArrayList<>();
    static int maxCount = Integer.MIN_VALUE;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int[][] grid = new int[n][n];
        visited = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int value = sc.nextInt();

                if(value == 1){
                    arr.add(new int[]{i,j});
                }

                grid[i][j] = value;
            }
        }

        dfs(0);

        System.out.print(maxCount);
    }

    static void dfs(int idx){
        if(idx == arr.size()){
            int count =0;
            for(int i=0; i<n; i++){
                for(int j=0; j<n; j++){
                    if(visited[i][j]){
                        count++;
                    }
                }
            }
            maxCount = Math.max(maxCount,count);
            return;
        }

            for(int j=0; j<3; j++){
                int[] cur = arr.get(idx);
                int x = cur[0];
                int y = cur[1];

                visited[x][y] = true;
                if(j==0){
                    ArrayList<int[]> bt = new ArrayList<>();
                    for(int c=0; c<4; c++){
                        int nx = x+bomb1x[c];
                        int ny = y+bomb1y[c];

                        if(nx>=n || ny>=n|| nx<0 || ny<0) continue;
                        if(visited[nx][ny]) continue;

                        visited[nx][ny] = true;
                        bt.add(new int[]{nx,ny});
                    }
                    dfs(idx+1);
                    for(int c=0; c<bt.size(); c++){
                        int[] back = bt.get(c);
                        int bx=back[0];
                        int by=back[1];
                        visited[bx][by] =false;
                    }
                    visited[x][y] =false;
                }

                if(j==1){
                    ArrayList<int[]> bt = new ArrayList<>();
                    for(int c=0; c<4; c++){
                        int nx = x+bomb2x[c];
                        int ny = y+bomb2y[c];

                        if(nx>=n || ny>=n|| nx<0 || ny<0) continue;
                        if(visited[nx][ny]) continue;

                        visited[nx][ny] = true;
                        bt.add(new int[]{nx,ny});
                    }
                    dfs(idx+1);
                    for(int c=0; c<bt.size(); c++){
                        int[] back = bt.get(c);
                        int bx=back[0];
                        int by=back[1];
                        visited[bx][by] =false;
                    }
                    visited[x][y] =false;
                }

                if(j==2){
                    ArrayList<int[]> bt = new ArrayList<>();
                    for(int c=0; c<4; c++){
                        int nx = x+bomb3x[c];
                        int ny = y+bomb3y[c];

                        if(nx>=n || ny>=n|| nx<0 || ny<0) continue;
                        if(visited[nx][ny]) continue;

                        visited[nx][ny] = true;
                        bt.add(new int[]{nx,ny});
                    }
                    dfs(idx+1);
                    for(int c=0; c<bt.size(); c++){
                        int[] back = bt.get(c);
                        int bx=back[0];
                        int by=back[1];
                        visited[bx][by] =false;
                    }
                    visited[x][y] =false;
                }
            }
        
    }
}