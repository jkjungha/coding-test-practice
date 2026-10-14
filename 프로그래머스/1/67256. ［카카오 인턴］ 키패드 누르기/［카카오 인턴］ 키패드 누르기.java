import java.util.*;

class Solution {
    public String solution(int[] numbers, String hand) {
        String answer = "";
        
        int[] indexL = new int[2];
        int[] indexR = new int[2];
        //1,4,7 -> 왼 손가락
        //3,6,9 -> 오 손가락
        //2,5,8,0 -> 더 가까운 손가락 || 손잡이에 따라 
        indexL[0] = 3;indexL[1] = 0;
        indexR[0] = 3;indexR[1] = 2;
        
        
        for(int i=0;i<numbers.length;i++){
            if(numbers[i] % 3 == 1){
                answer += "L";
                indexL[0] = numbers[i]/3;
                indexL[1] = 0;
            }else if(numbers[i] != 0 && numbers[i] % 3 == 0){
                answer += "R";
                indexR[0] = numbers[i]/3 -1;
                indexR[1] = 2;
            }else{
                int[] location = getLocation(numbers[i]);
                
                int distL = Math.abs(indexL[0] - location[0]) + Math.abs(indexL[1] - location[1]);
                int distR = Math.abs(indexR[0] - location[0]) + Math.abs(indexR[1] - location[1]);
                
                if(distL == distR){
                    if(hand.equals("left")){
                        answer += "L";
                        indexL[0] = location[0];
                        indexL[1] = location[1];
                    }else{
                        answer += "R";
                        indexR[0] = location[0];
                        indexR[1] = location[1];
                    }
                }else if(distL > distR){
                    answer += "R";
                    indexR[0] = location[0];
                    indexR[1] = location[1];
                }else{
                    answer += "L";
                    indexL[0] = location[0];
                    indexL[1] = location[1];
                }
                
            }
        }
        
        return answer;
    }
    
    int[] getLocation(int num){
        if(num == 0){
            return new int[]{3,1};
        }else{
            return new int[]{num/3, 1};
        }
    }
}