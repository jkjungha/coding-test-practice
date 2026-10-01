import java.util.*;

class Solution {
    public int[] solution(int brown, int yellow) {
        List<Integer> answer = new ArrayList<>();
        
        //1. 전체 수 구하기
        int by = brown + yellow;
        
        //2. 노란색으로 나올 수 있는 경우의 수 찾기
        for(int i=1;i<=yellow;i++){
            if(yellow%i == 0){
                int o = yellow/i;
                if((o+2)*(i+2) == by){
                    answer.add(o+2);
                    answer.add(i+2);
                    break;
                }
            }
        }
        
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}