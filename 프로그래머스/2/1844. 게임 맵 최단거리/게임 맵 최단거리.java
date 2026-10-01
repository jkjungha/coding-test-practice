import java.util.*;

class Solution {
    public int solution(int[][] maps) {
        Queue<int[]> queue = new ArrayDeque<>();
        
        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};
        int n = maps.length;
        int m = maps[0].length;
        int[][] visited = new int[n][m];
        
        queue.offer(new int[]{0,0});
        visited[0][0] = 1;
        
        while(!queue.isEmpty()){
            int[] state = queue.poll();
            int x = state[0];
            int y = state[1];
            
            if(x == n-1 && y == m-1){
                return visited[x][y];
            }
            
            for(int i=0;i<4;i++){
                int nx = x + dx[i];
                int ny = y + dy[i];
                
                if(nx < 0 || nx >= n || ny < 0 || ny >= m) continue;
                if(maps[nx][ny] == 0 || visited[nx][ny] > 0) continue;
                
                queue.offer(new int[]{nx, ny});
                visited[nx][ny] = visited[x][y] + 1;
            }
        }
        
        return -1;
    }
}