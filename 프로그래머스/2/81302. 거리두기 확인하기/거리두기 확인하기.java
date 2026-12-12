import java.util.*;

class Solution {
    public int[] solution(String[][] places) {
        List<Integer> answer = new ArrayList<>();
        
        for(int i=0;i<5;i++){
            int a = 1;
            String[][] map = new String[5][5];
            for(int j=0;j<5;j++){
                map[j] = places[i][j].split("");
            }
            
            outer:
            for(int j=0;j<5;j++){
                for(int k=0;k<5;k++){
                    if(map[j][k].equals("P") && !bfs(map, j, k)){
                        a = 0;
                        break outer;
                    }
                }
            }
            
            answer.add(a);
            
        }
        
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
    
    boolean bfs(String[][] map, int j, int k){
        Queue<int[]> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[5][5];
        int[] dx = {1,0,0,-1};
        int[] dy = {0,1,-1,0};
        
        queue.offer(new int[]{j,k,0});
        visited[j][k] = true;
        
        while(!queue.isEmpty()){
            int[] cur = queue.poll();
            int x = cur[0];
            int y = cur[1];
            int d = cur[2];
            
            if(d == 2){
                break;
            }
            
            for(int i=0;i<4;i++){
                int rx = x + dx[i];
                int ry = y + dy[i];
                if(rx<0||rx>=5||ry<0||ry>=5) continue;
                if(visited[rx][ry]) continue;
                
                if(map[rx][ry].equals("O")){
                    queue.offer(new int[]{rx,ry,d+1});
                    visited[rx][ry] = true;
                }else if(map[rx][ry].equals("X")){
                    visited[rx][ry] = true;
                }else if(map[rx][ry].equals("P")){
                    return false;
                }
            }
            
        }
        return true;
    }
}