import java.util.*;

class Solution {
    boolean[] visited;
    int max;
    
    public int solution(int k, int[][] dungeons) {
        
        visited = new boolean[dungeons.length];
        max = 0;
        
        dfs(k, dungeons, 0);
    
        return max;
    }
    
    void dfs(int k, int[][] dungeons, int num){
        max = Math.max(max, num);
        
        for(int i=0;i<dungeons.length;i++){
            if(!visited[i] && dungeons[i][0] <= k){
                visited[i] = true;
                dfs(k - dungeons[i][1], dungeons, num+1);
                visited[i] = false;
            }
        }
    }
}