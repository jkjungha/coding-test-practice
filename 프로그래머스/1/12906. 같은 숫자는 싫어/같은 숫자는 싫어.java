import java.util.*;

public class Solution {
    public int[] solution(int [] arr) {
        List<Integer> answer = new ArrayList<>();
        
        
        if(arr.length == 0){
            return new int[0];
        }else{
            answer.add(arr[0]);
        }
        
        for(int i=1; i<arr.length;i++){
            int a = answer.getLast();
            if(a == arr[i]){
                continue;
            }else{
                answer.add(arr[i]);
            }
        }

        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}