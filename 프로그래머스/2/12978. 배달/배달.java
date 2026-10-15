import java.util.*;

class Solution {
    Map<Integer, List<int[]>> map;
    int[] dist;
    public int solution(int N, int[][] road, int K) {
        int answer = 0;
        map = new HashMap<>();
        dist = new int[N+1];

        //거리간 시간 저장
        for(int i=0;i<road.length;i++){
            int a = road[i][0];
            int b = road[i][1];
            int c = road[i][2];
            
            map.computeIfAbsent(a, m -> new ArrayList<>()).add(new int[]{b,c});
            map.computeIfAbsent(b, m -> new ArrayList<>()).add(new int[]{a,c});
        }
        
        Arrays.fill(dist, Integer.MAX_VALUE);
        
        //다익스트라 적용
        dist[1] = 0;
        dfs(1, 0);
        
        //시간 체크
        for(int i=1;i<=N;i++){
            if(dist[i] <= K){
                answer++;
            }
        }

        return answer;
    }
    
    void dfs(int cur, int beforeDist){
        
        for(int[] node : map.getOrDefault(cur, new ArrayList<>())){
            int other = node[0];
            int shortDist = node[1];
            
            if(dist[other] > beforeDist + shortDist){
                dist[other] = beforeDist + shortDist;
            }else{
                continue;
            }
            
            dfs(other, dist[other]);
        }
    }
}