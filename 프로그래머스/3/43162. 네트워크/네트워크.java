import java.util.*;

class Solution {
    public int solution(int n, int[][] computers) {
        int answer = 0;
        //방문한 노드
        boolean[] visited = new boolean[n];
        
        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(computers, visited, i, n);
                answer++;
            }
        }
    
        return answer;
    }
    
    public void dfs(int[][] computers, boolean[] visited, int cur, int n){
        visited[cur] = true;
        
        for(int i=0;i<n;i++){
            if(computers[cur][i] == 1 && !visited[i]){
                dfs(computers, visited, i, n);
            }
        }
    }
}