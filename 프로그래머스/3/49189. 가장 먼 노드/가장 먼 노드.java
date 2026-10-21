import java.util.*;

class Solution {
    public int solution(int n, int[][] edge) {
        int answer = 0;
        
        List<List<Integer>> graph = new ArrayList<>();
        int[] dist = new int[n+1];
        Queue<Integer> queue = new ArrayDeque<>();
        
        Arrays.fill(dist, -1);
            
        for(int i=0;i<=n;i++){
            graph.add(new ArrayList<>());
        }
        
        for(int i=0;i<edge.length;i++){
            int[] nodeLink = edge[i];
            graph.get(nodeLink[0]).add(nodeLink[1]);
            graph.get(nodeLink[1]).add(nodeLink[0]);
        }
        
        queue.offer(1);
        dist[1] = 0;
        
        while(!queue.isEmpty()){
            int q = queue.poll();
            
            for(Integer node : graph.get(q)){
                if(dist[node] == -1){
                    queue.offer(node);
                    dist[node] = dist[q] + 1;
                }
            }
        }
        
        int max = 0;
        for(int i=1;i<=n;i++){
            if(max < dist[i]){
                max = dist[i];
            }
        }
        
        for(int i=1;i<=n;i++){
            if(max == dist[i]){
                answer++;
            }
        }
            
        
        return answer;
    }
}