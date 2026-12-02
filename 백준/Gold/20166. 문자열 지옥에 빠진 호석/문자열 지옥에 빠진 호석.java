import java.util.*;
import java.io.*;

public class Main{
    static int[][] deltas ={{0, 1}, {0, -1}, {1, 0}, {-1, 0},
                     {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
    static char[][] board;
    public static void main(String[] args) throws IOException{
        Map<String, Integer> history = new HashMap<>();
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int height = Integer.parseInt(st.nextToken());
        int width = Integer.parseInt(st.nextToken());
        int cntStr = Integer.parseInt(st.nextToken());
        
        board = new char[height][width];
        for(int i = 0; i < height; i++){
            String row = br.readLine();
            for(int j = 0; j < width; j++){
                board[i][j] = row.charAt(j);    
            }
        }
        
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < cntStr; i++){
            String targetStr = br.readLine();
            
            if(history.containsKey(targetStr)){
                sb.append(history.get(targetStr) + "\n");
                continue;
            }
            
            int cnt = search(targetStr);
            sb.append(cnt + "\n");
            
            history.put(targetStr, cnt);
        }
        
        System.out.println(sb.toString());
    }
    
    static int search(String target){
        int cnt = 0;
        
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[i].length; j++){
                if(target.charAt(0) == board[i][j]){
                    cnt += dfs(i, j, 1, target);     
                }         
            }
        }
        
        return cnt;
    }
    
    static int dfs(int x, int y, int idx, String target){
        if(idx == target.length()) return 1;
        
        int cnt = 0;
        
        for(int[] delta: deltas){
            int nextX = x + delta[0];
            int nextY = y + delta[1];
            
            int[] nextPoint = {nextX, nextY};
            
            adjust(nextPoint);
            nextX = nextPoint[0];
            nextY = nextPoint[1];
            
            char nextChar = board[nextX][nextY];
            
            if(target.charAt(idx) == nextChar){
                cnt += dfs(nextX, nextY, idx + 1, target);
            }
        }
        
        return cnt;
    }
    
    static void adjust(int[] point){
        if(point[0] == -1) point[0] = board.length - 1;
        if(point[1] == -1) point[1] = board[0].length - 1;
        
        point[0] = point[0] % board.length;
        point[1] = point[1] % board[0].length;
    }
}
