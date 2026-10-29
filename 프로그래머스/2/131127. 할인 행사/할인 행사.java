import java.util.*;

class Solution {
    public int solution(String[] want, int[] number, String[] discount) {
        int answer = 0;
        
        Map<String, Integer> map = new HashMap<>();
        Map<String, Integer> check = new HashMap<>();
        
        int start = 0;
        int end = 10;
        
        for(int i=0;i<want.length;i++){
            map.put(want[i], number[i]);
        }
        
        for(int i=start;i<end;i++){
            check.put(discount[i], check.getOrDefault(discount[i], 0) + 1);
        }
        if(check.equals(map)){
            answer++;
        }
        
        while(end < discount.length){
            check.put(discount[start], check.get(discount[start])-1);
            if(check.get(discount[start]) == 0) check.remove(discount[start]);
            check.put(discount[end], check.getOrDefault(discount[end], 0)+1);
            
            if(check.equals(map)){
                answer++;
            }
        
            start++;
            end++;
        }
    
        
        return answer;
    }
}