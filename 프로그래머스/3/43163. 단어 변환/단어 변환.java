import java.util.*;

class Solution {
    
    public int solution(String begin, String target, String[] words) {
        Map<String, List<String>> map = new HashMap<>();
        int answer = 0;
        Map<String, Integer> dist = new HashMap<>();
        
        for(int j=0;j<words.length;j++){
            for(int k=j+1;k<words.length;k++){
                String word1 = words[j];
                String word2 = words[k];
                int t = 0;
                for(int i=0;i<word1.length();i++){
                    char a = word1.charAt(i);
                    char b = word2.charAt(i);
                    if(a != b){
                        t++;
                    }
                }
                if(t == 1){
                    map.computeIfAbsent(word1, m -> new ArrayList<>()).add(word2);
                    map.computeIfAbsent(word2, m -> new ArrayList<>()).add(word1);
                }
            }
        }
        
        Queue<String> queue = new ArrayDeque<>();
        dist.put(begin, 0);
        for(int i=0;i<words.length;i++){
            String next = words[i];
            int t = 0;
            for(int j=0;j<begin.length();j++){
                char a = begin.charAt(j);
                char b = next.charAt(j);
                if(a != b){
                    t++;
                }
            }
            if(t == 1){
                if(next.equals(target)){
                    return 1;
                }else{
                    queue.offer(next);
                    dist.put(next, 1);
                }
            }
        }
        
        while(!queue.isEmpty()){
            String cur = queue.poll();
            
            for(String next : map.getOrDefault(cur, new ArrayList<>())){
                if(next.equals(target)){
                    return dist.get(cur)+1;
                }
                if(dist.containsKey(next)) continue;
                dist.put(next, dist.get(cur) + 1);
                queue.offer(next);
            }
        }

        return answer;
    }
}