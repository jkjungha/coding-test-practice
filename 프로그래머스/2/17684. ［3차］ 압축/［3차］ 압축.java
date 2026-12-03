import java.util.*;

class Solution {
    public int[] solution(String msg) {
        List<Integer> answer = new ArrayList<>();
        Map<String, Integer> dict = new HashMap<>();
        String[] msgStr = msg.split("");
        String w = "";
        
        for(char c = 'A'; c <= 'Z';c++){
            dict.put(String.valueOf(c), c - 'A' + 1);
        }
        
        for(int i=0;i<msgStr.length;i++){
            String c = msgStr[i];
            w += c;
            if(!dict.containsKey(w)){
                dict.put(w, dict.size()+1);
                answer.add(dict.get(w.substring(0,w.length()-1)));
                w = c;
            }
        }
        
        if(!w.isEmpty()){
            answer.add(dict.get(w));
        }
        
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}