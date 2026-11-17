import java.util.*;

class Solution {
    public int solution(int[] citations) {
        int answer = 0;
        int h = 1;
        int n = citations.length;
        
        Arrays.sort(citations);
        
        while(h <= n){
            if(0 <= n-h && citations[n-h] >= h){
                answer = h;
            }
            h++;
        }
        
        return answer;
    }
}