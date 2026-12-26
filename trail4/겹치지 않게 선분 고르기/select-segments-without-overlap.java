import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static int n;
    static int[][] segments;
    static int maxCount = 0;
    static ArrayList<int[]> chosen = new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        segments = new int[n][2];
        for (int i = 0; i < n; i++) {
            segments[i][0] = sc.nextInt();
            segments[i][1] = sc.nextInt();
        }

        dfs(0);
        System.out.println(maxCount);
    }

    static void dfs(int depth) {
        if(depth == n){
            maxCount = Math.max(maxCount, chosen.size());
            return;
        }

        if(canPick(segments[depth])){
            chosen.add(segments[depth]);
            dfs(depth + 1);
            chosen.remove(chosen.size()-1);
        }

        dfs(depth+1);
    }

    static boolean canPick(int[] cur){
        for(int[] s : chosen){
            if(s[1]>=cur[0] && cur[1]>=s[0]){
                return false;
            }
        }
        return true;
    }
}