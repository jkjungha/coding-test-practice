import java.util.*;

class Solution {
    public int solution(int m, int n, int[][] puddles) {
        int answer = 0;
        int[][] path = new int[m][n];
        
        for(int[] puddle : puddles){
            int pudX = puddle[0];
            int pudY = puddle[1];
            
            path[pudX-1][pudY-1] = -1;
        }
        path[0][0] = 1;
        
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int total = 0;
                if(path[i][j] == -1){
                    path[i][j] = 0;
                    continue;
                }
                if(i == 0 && j== 0){
                    continue;
                }
                if(i-1 >= 0){
                    total += path[i-1][j];
                }
                if(j-1 >= 0){
                    total += path[i][j-1];
                }
                path[i][j] = total%1000000007;
            }
        }
        
        answer = path[m-1][n-1];
        
        return answer;
    }
}