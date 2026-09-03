import java.util.*;

class Solution {
    int[][] keypad = {{3, 1}, {0, 0}, {0, 1}, 
                     {0, 2}, {1, 0}, {1, 1},
                     {1, 2}, {2, 0}, {2, 1}, 
                     {2, 2}, {3, 0}, {3, 2}};
    
    public int solution(String numbers) {
        int answer = Integer.MAX_VALUE;
        
        int[][][] dp = new int[numbers.length() + 1][12][12];
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[i].length; j++){
                Arrays.fill(dp[i][j], Integer.MAX_VALUE);
            }
        }
        
        dp[0][4][6] = 0;
        
        for(int i = 0 ; i < dp.length - 1; i++){
            for(int j = 0; j < dp[i].length; j++){
                for(int k = 0; k < dp[i][j].length; k++){
                    if(dp[i][j][k] == Integer.MAX_VALUE) continue;
                    
                    int target = numbers.charAt(i) - '0';
                    int[] des = keypad[target];
                    int[] pos1 = keypad[j];
                    int[] pos2 = keypad[k];
                    
                    if(target != k) {
                        dp[i + 1][target][k] = Math.min(dp[i + 1][target][k], dp[i][j][k] + getDistance(des, pos1));
                    }
                    
                    if(target != j){
                        dp[i + 1][j][target] = Math.min(dp[i + 1][j][target], dp[i][j][k] + getDistance(des, pos2));
                    }
                    
                }
            }
        }
        
        for(int i = 0; i < 12; i++){
            for(int j = 0; j < 12; j++){
                answer = Math.min(answer, dp[numbers.length()][i][j]);    
            }
        }
        
        return answer;
    }
    
    private int getDistance(int[] pos1, int[] pos2){
        int width = Math.abs(pos1[0] - pos2[0]);
        int height = Math.abs(pos1[1] - pos2[1]);
        
        int distance = Math.min(width, height) * 3 + Math.abs(width - height) * 2;
        
        return Math.max(1, distance);
    }
}

// 1. 왼쪽, 오른쪽 손 중 더 짧은 이동 거기를 탐색한다.
// 2. 해당 손 이동

// 1. 각 번호의 좌표를 지정 *은 10, #은 11
// 2. dp로 [횟수][왼손 위치][오른손 위치] 형태로 가중치 기록
// 3. 최종 횟수의 가중치 중 가장 최솟 값을 리턴