import java.util.*;

class Solution {
    public int[] solution(int[] numbers) {
        int[] answer = new int[numbers.length];
        Arrays.fill(answer, -1);
        
        Deque<Integer> stack = new ArrayDeque<>();
        
        for(int i=0;i<numbers.length;i++){
            while(!stack.isEmpty()){
                int index = stack.peek();
                if(numbers[index] < numbers[i]){
                    stack.pop();
                    answer[index] = numbers[i];
                }else{
                    break;
                }
            }
            stack.push(i);
        }
        
        return answer;
    }
}