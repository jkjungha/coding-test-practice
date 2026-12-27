import java.util.*;

class Solution {
    public int solution(int[] queue1, int[] queue2) {
        int count = 0;
        long a = 0;
        long b = 0;
        int n = queue1.length;
        
        Queue<Integer> q1 = new ArrayDeque<>();
        Queue<Integer> q2 = new ArrayDeque<>();
        
        for(int x : queue1){
            q1.offer(x);
            a += x;
        }
        for(int x : queue2){
            q2.offer(x);
            b += x;
        }
        
        if((a+b)%2 != 0){
            return -1;
        }
        
        while(count <= 4*n){
            if(a > b){
                int p = q1.poll();
                a -= p;
                q2.offer(p);
                b += p;
            }else if(a < b){
                int p = q2.poll();
                b -= p;
                q1.offer(p);
                a += p;
            }else{
                return count;
            }
            count++;
        }
        
        return -1;
    }
}