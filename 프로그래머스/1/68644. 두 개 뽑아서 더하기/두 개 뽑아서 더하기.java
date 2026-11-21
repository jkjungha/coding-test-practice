import java.util.*;

class Solution {
    public int[] solution(int[] numbers) {
        Set<Integer> answer = new TreeSet<>();
        
        for(int i=0;i<numbers.length;i++){
            for(int j=i+1;j<numbers.length;j++){
                int num = numbers[i] + numbers[j];
                answer.add(num);
            }
        }
        
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}