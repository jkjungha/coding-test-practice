import java.util.*;

class Solution {
    public int[] solution(String[] operations) {
        int[] answer = new int[]{0,0};
        PriorityQueue<Integer> minPQ = new PriorityQueue<>();
        PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());
        
        
        for(String operation : operations){
            String[] str = operation.split(" ");
            if(str[0].equals("I")){
                minPQ.offer(Integer.parseInt(str[1]));
                maxPQ.offer(Integer.parseInt(str[1]));
            }else if(!minPQ.isEmpty()){
                if(str[1].equals("1")){
                    int max = maxPQ.poll();
                    minPQ.remove(max);
                }else{
                    int min = minPQ.poll();
                    maxPQ.remove(min);
                }
            }
        }
        
        if(!minPQ.isEmpty()){
            answer[0] = maxPQ.peek();
            answer[1] = minPQ.peek();
        }
        
        return answer;
    }
}