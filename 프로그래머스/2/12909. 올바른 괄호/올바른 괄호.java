import java.util.*;

class Solution {
    boolean solution(String s) {
        boolean answer = true;

        Deque<String> deque = new ArrayDeque<>();
        
        for(char c : s.toCharArray()){
            if(c == '('){
                deque.push("(");
            }else{
                if(!deque.isEmpty() && deque.peek().equals("(")){
                    deque.pop();
                }else{
                    answer = false;
                    break;
                }
            }
        }
        
        if(!deque.isEmpty()){
            answer = false;
        }

        return answer;
    }
}