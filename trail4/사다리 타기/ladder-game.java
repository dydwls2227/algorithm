import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
public class Main {
    static ArrayList<int[]> dir = new ArrayList<>();
    static ArrayList<int[]> chosen = new ArrayList<>();
    static int[] result;
    static int n;
    static int minCount = Integer.MAX_VALUE;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int m = sc.nextInt();
        for(int i = 0; i < m; i++){
            int a = sc.nextInt();
            int b = sc.nextInt();
            dir.add(new int[] {b,a}); // (행,열)
        }

        dir.sort((x,y)->x[0]-y[0]);

        result = simulate(dir);

        dfs(0);

        System.out.println(minCount);

    }

    static void dfs(int depth){
        if(depth == dir.size()){
            int[] ans = simulate(chosen);
            if(Arrays.equals(result,ans)){
                minCount = Math.min(minCount, chosen.size());
            }
            return;
        }

        chosen.add(dir.get(depth));
        dfs(depth+1);
        chosen.remove(chosen.size()-1);

        dfs(depth+1);
    }

    static int[] simulate(ArrayList<int[]> key){
        int[] ans = new int[n];
        for(int i=1; i<=n; i++){
            int c = i;

            for(int[] cur : key){
                if(c==cur[1]){
                    c++;
                }else if(c==cur[1]+1){
                    c--;
                }
            }
            ans[i-1] = c;
        }

        return ans;
    }
}