import java.util.*;

class Solution {
    public int[] solution(int[] array, int[][] commands) {
        List<Integer> answer = new ArrayList<>();
        
        for(int a=0;a<commands.length;a++){
            int i = commands[a][0];
            int j = commands[a][1];
            int k = commands[a][2];
            
            List<Integer> tmp = Arrays.stream(array, i-1, j)
                .boxed().sorted().toList();
            
            answer.add(tmp.get(k-1));
        }
        
        
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}