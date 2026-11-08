import java.util.*;

class Solution {
    public int solution(int n, int k) {
        int answer = 0;
        String varNum = "";
        
        //1.진수 변경
        varNum = Integer.toString(n, k);
        //2.부분 숫자 자르기
        for(String num : varNum.split("0")){
            if(num.isEmpty()) continue;
            long numLong = Long.parseLong(num);
            //3.소수인지 확인
            if(isPrime(numLong)) answer++;
        }
        
        return answer;
    }
    
    boolean isPrime(long num){
        boolean r = true;
        if(num < 2) return false;
        
        for(long i = 2; i*i <= num ; i++){
            if(num % i == 0){
                r = false;
                break;
            }
        }
        
        return r;
    }
}