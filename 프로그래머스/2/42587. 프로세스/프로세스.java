import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        int answer = 0;
        Queue<int[]> q = new ArrayDeque<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        
        for(int i=0;i<priorities.length;i++){
            q.offer(new int[]{i, priorities[i]});
            pq.offer(priorities[i]);
        }
        
        
        while(!q.isEmpty()){
            int[] cur = q.poll();
            int turn = cur[0];
            int pri = cur[1];
            
            if(pri < pq.peek()){
                q.offer(cur);
            }else{
                pq.poll();
                answer++;
                if(turn == location){
                    break;
                }
            }
        }
        
        return answer;
    }
}