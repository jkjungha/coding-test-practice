import java.util.*;

class Solution {
    public int solution(String str1, String str2) {
        int answer = 0;
        
        Map<String, Integer> map1 = new HashMap<>();
        Map<String, Integer> map2 = new HashMap<>();
        
        Set<String> set = new HashSet<>();
        
        String s1 = str1.toLowerCase();
        String s2 = str2.toLowerCase();
        
        for(int i=0;i<s1.length() - 1;i++){
            char c1 = s1.charAt(i);
            char c2 = s1.charAt(i+1);
            
            if('a' <= c1 && c1 <= 'z' && 'a' <= c2 && c2 <= 'z'){
                String str = c1 +""+ c2;
                map1.put(str, map1.getOrDefault(str, 0)+1);
            }
        }
        
        for(int i=0;i<s2.length() - 1;i++){
            char c1 = s2.charAt(i);
            char c2 = s2.charAt(i+1);
            
            if('a' <= c1 && c1 <= 'z' && 'a' <= c2 && c2 <= 'z'){
                String str = c1 +""+ c2;
                map2.put(str, map2.getOrDefault(str, 0)+1);
            }
        }
        
        set.addAll(map1.keySet());
        set.addAll(map2.keySet());
        
        int inter = 0;
        int union = 0;
        
        for(String key : set){
            int n1 = map1.getOrDefault(key, 0);
            int n2 = map2.getOrDefault(key, 0);
            
            inter += Math.min(n1, n2);
            union += Math.max(n1, n2);
            
        }
        
        if(union == 0) return 65536;
        
        answer = (int) ((double)inter / union * 65536);
            
        return answer;
    }
}