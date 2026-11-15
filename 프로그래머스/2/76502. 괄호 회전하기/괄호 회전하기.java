import java.util.*;

class Solution {
    public int solution(String s) {
        int answer = 0;
        
        for(int i=0;i<s.length();i++){
            Deque<Character> stack = new ArrayDeque<>();
            String str = s.substring(i) + s.substring(0,i);
            boolean b = true;
            for(int j=0;j<str.length();j++){
                char c = str.charAt(j);
                if(c == '(' || c == '[' || c == '{'){
                    stack.push(c);
                }else if(c == ')' && !stack.isEmpty() && stack.peek() == '(') {
                    stack.pop();
                }else if(c == ']' && !stack.isEmpty() && stack.peek() == '[') {
                    stack.pop();
                }else if(c == '}' && !stack.isEmpty() && stack.peek() == '{') {
                    stack.pop();
                }else{
                    b = false;
                    break;
                }
            }
            if(stack.isEmpty() && b){
                answer++;
            }
        }
        
        
        
        return answer;
    }
}