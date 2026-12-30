import java.util.Scanner;
public class Main {
    static int[][] grid;
    static int m,c;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        m = sc.nextInt();
        c = sc.nextInt();
        grid = new int[n][n];
        boolean[][] visited = new boolean[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        
        int answer = Integer.MIN_VALUE;
        
        for(int r1 = 0; r1<n; r1++){
            for(int c1 = 0; c1<=n-m; c1++){
                for(int r2 = 0; r2<n; r2++){
                    for(int c2 = 0; c2<=n-m; c2++){
                        if (r1 == r2 && !(c2 >= c1 + m || c1 >= c2 + m)) continue;
                        answer = Math.max(answer, best(r1,c1,0,0,0)+best(r2,c2,0,0,0));
                    }
                }
            }
        }

        System.out.println(answer);
                
    }

    static int best(int row, int col, int k, int cost,int val){
        if(k==m) return cost;

        int w = grid[row][col+k];
        int take = 0;
        if(val+w<=c){
            take = best(row,col,k+1,cost+w*w,val+w);
        }
        int skip = best(row,col,k+1,cost,val);
        
        return Math.max(take,skip);
    }
}