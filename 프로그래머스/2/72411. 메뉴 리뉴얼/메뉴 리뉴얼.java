import java.util.*;

class Solution {
    Map<String, Integer> map;
    public String[] solution(String[] orders, int[] course) {
        List<String> answer = new ArrayList<>();
        map = new HashMap<>();
        
        for(int i=0;i<orders.length;i++){
            String[] order = orders[i].split("");
            
            Arrays.sort(order);
            dfsString(order, 0, "");
        }
        
        for(int i=0;i<course.length;i++){
            int max = 0;
            for(String key : map.keySet()){
                if(key.length() == course[i]){
                    max = Math.max(map.get(key), max);
                }
            }
            
            if(max >= 2){
                for(String key : map.keySet()){
                    if(key.length() == course[i] && map.get(key) == max){
                        answer.add(key);
                    }
                }
            }
        }
        
        Collections.sort(answer);
        
        return answer.toArray(new String[0]);
    }
    
    void dfsString(String[] order, int i, String str){
        
        for(int j=i;j<order.length;j++){
            String next = str + order[j];
            if(next.length() >=2){
                map.put(next, map.getOrDefault(next, 0)+1);
            }
            dfsString(order, j+1, next);
        }
    }
}