import java.util.*;

class Solution {
    public int solution(int x, int y, int n) {
        if(x == y) return 0;
        
        int[] dist = new int[y+1];
        Arrays.fill(dist, -1);
        dist[x] = 0;
        
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(x);
        
        while(!queue.isEmpty()){
            int cur = queue.poll();
            
            for(int next : new int[]{cur+n, cur*2, cur*3}){
                if(next == y) return dist[cur]+1;
                if(next < y && dist[next] == -1){
                    dist[next] = dist[cur] + 1;
                    queue.offer(next);
                }
            }
        }
        
        return -1;
    }
}