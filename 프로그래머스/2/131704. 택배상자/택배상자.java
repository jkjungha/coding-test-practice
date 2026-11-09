import java.util.*;

class Solution {
    public int solution(int[] order) {
        int answer = 0;
        //보조 컨테이너
        Deque<Integer> stack = new ArrayDeque<>();
        int startNum = 1;
        
        for(int i=0;i<order.length;i++){
            int boxNum = order[i];
            
            if(startNum == boxNum){
                answer++;
                startNum++;
            }else if(startNum < boxNum){
                for(int j=startNum;j<boxNum;j++){
                    stack.push(j);
                }
                answer++;
                startNum = boxNum+1;
            }else if(!stack.isEmpty() && stack.peek() == boxNum){
                stack.pop();
                answer++;
            }else{
                break;
            }
        }
        
        
        return answer;
    }
}