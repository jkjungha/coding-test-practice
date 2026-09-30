import java.util.*;

class Solution {
    public int[] solution(int[] answers) {
        List<Integer> answer = new ArrayList<>();
        int[] score = new int[3];
        
        int[] first = {1,2,3,4,5};
        int[] second = {2,1,2,3,2,4,2,5};
        int[] third = {3,3,1,1,2,2,4,4,5,5};
        
        for(int i=0;i<answers.length;i++){
            if(answers[i] == first[i % first.length]){
                score[0] += 1;
            }
            if(answers[i] == second[i % second.length]){
                score[1] += 1;
            }
             if(answers[i] == third[i % third.length]){
                score[2] += 1;
            }
        }
        
        int max = Math.max(score[0], Math.max(score[1], score[2]));
        
        for(int i=0;i<3;i++){
            if(max == score[i]){
                answer.add(i+1);
            }
        }
        
        
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}