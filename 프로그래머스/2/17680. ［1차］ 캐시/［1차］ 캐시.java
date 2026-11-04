import java.util.*;

class Solution {
    public int solution(int cacheSize, String[] cities) {
        int answer = 0;
        Queue<String> queue = new ArrayDeque<>();
        
        if(cacheSize == 0){
            return 5*cities.length;
        }
        
        for(String cityW : cities){
            String city = cityW.toLowerCase();
            if(queue.contains(city)){
                answer += 1;
                queue.remove(city);
                queue.offer(city);
            }else{
                answer += 5;
                if(queue.size() >= cacheSize){
                    queue.poll();
                    queue.offer(city);
                }else{
                    queue.offer(city);
                }
            }
        }
        
        return answer;
    }
}