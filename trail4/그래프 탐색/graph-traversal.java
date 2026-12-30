import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    static ArrayList<Integer>[] graph;
    static boolean[] visited;
    static int count = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] u = new int[m];
        int[] v = new int[m];
        for (int i = 0; i < m; i++) {
            u[i] = sc.nextInt();
            v[i] = sc.nextInt();
        }

        graph = new ArrayList[n+1];
        visited = new boolean[n+1];

        for(int i=1; i<=n; i++){
            graph[i] = new ArrayList<>();
        }

        for(int i=0; i<m; i++){
            graph[u[i]].add(v[i]);
            graph[v[i]].add(u[i]);
        }

        visited[1]=true;
        dfs(1);
        System.out.println(count);
        
    }

    static void dfs(int cur){
        for(int next : graph[cur]){
            if(!visited[next]){
                visited[next] = true;
                dfs(next);
                count++;
            }
        }
    }
}