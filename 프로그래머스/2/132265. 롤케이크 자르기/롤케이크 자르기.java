import java.util.*;

class Solution {
    public int solution(int[] topping) {
        int answer = 0;
        
        Map<Integer, Integer> mapR = new HashMap<>();
        Set<Integer> mapL = new HashSet<>();
        
        for(int i=0;i<topping.length;i++){
            mapR.put(topping[i], mapR.getOrDefault(topping[i], 0) + 1);
        }
        
        for(int i=0;i<topping.length-1;i++){
            mapL.add(topping[i]);
            
            if(mapR.get(topping[i]) == 1){
                mapR.remove(topping[i]);
            }else{
                mapR.put(topping[i], mapR.get(topping[i]) - 1);
            }
            
            if(mapL.size() == mapR.size()){
                answer++;
            }
        }
        
        return answer;
    }
}