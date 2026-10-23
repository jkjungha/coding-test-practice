import java.util.*;

class Solution {
    char[][] map;
    int n;int m;
    
    public int solution(String[] maps) {
        
        n = maps.length;
        m = maps[0].length();
        
        map = new char[n][m];
        
        int firstX = 0;
        int firstY = 0;
        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                map[i][j] = maps[i].charAt(j);
                if(maps[i].charAt(j) == 'S'){
                    firstX = i;
                    firstY = j;
                }
            }
        }
        
        int[] Lnode = bfs(firstX, firstY, 'L');
        
        if(Lnode[2] == -1){
            return -1;
        }
        
        int[] Enode = bfs(Lnode[0], Lnode[1], 'E');
        
        if(Enode[2] == -1){
            return -1;
        }
        
        return Lnode[2] + Enode[2];
    
    }
    
    int[] bfs(int firstX, int firstY, char endCar){
        int[][] dist = new int[n][m];
        Queue<int[]> queue = new ArrayDeque<>();
        
        int[] dx = {1,-1,0,0};
        int[] dy = {0,0,1,-1};
        
        for(int i=0;i<n;i++){
            Arrays.fill(dist[i], -1);
        }
        
        queue.offer(new int[]{firstX,firstY});
        dist[firstX][firstY] = 0;
        
        while(!queue.isEmpty()){
            int[] node = queue.poll();
            int x = node[0];
            int y = node[1];
        
            for(int i=0;i<4;i++){
                int X = x + dx[i];
                int Y = y + dy[i];
                if(X<0 || X>=n || Y<0 || Y>=m || map[X][Y] == 'X') continue;
                if(dist[X][Y] == -1){
                    queue.offer(new int[]{X,Y});
                    dist[X][Y] = dist[x][y] + 1;
                    if(map[X][Y] == endCar){
                        return new int[]{X,Y, dist[X][Y]};
                    }
                }
            }      
        }
        
        return new int[]{-1,-1,-1};
    }
}