import java.util.*;

class Solution {
    public long solution(int n, int[] times) {
        long answer = 0;
        
        int len = times.length;
        Arrays.sort(times);
        
        long left = 1;
        long right = (long)times[len-1]*n;
        
        while(left <= right){
            long mid = (left + right) / 2;
            
            long count = 0;
            for(int t : times){
                count += mid/t;
                if(count >= n) break;
            }
            
            if(count < n){
                left = mid + 1;
            }else{
                right = mid - 1;
                answer = mid;
            }
        }
        
        
        return answer;
    }
}