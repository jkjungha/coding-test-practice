import java.util.*;

class Solution {
    Set<Integer> set = new HashSet<>();
    boolean[] used;
    
    public int solution(String numbers) {
        int answer = 0;
        String cur = "";
        
        int n = numbers.length();
        used = new boolean[n];
        
        for(int i=0;i<n;i++){
            used[i] = true;
            dfs(numbers, cur + numbers.charAt(i));
            used[i] = false;
        }
        
        for(int x : set){
            if(isPrime(x)){
                answer++;
            }
        }
        
        return answer;
    }
    
    void dfs(String numbers, String cur){
        set.add(Integer.parseInt(cur));
        
        for(int i=0;i<numbers.length();i++){
            if(!used[i]){
                used[i] = true;
                dfs(numbers, cur + numbers.charAt(i));
                used[i] = false;
            }
        }
    }
    
    boolean isPrime(int num){
        boolean b = true;
        
        if(num <= 1) b = false;
        for(int i=2;i<num;i++){
            if(num % i == 0){
                b = false;
            }
        }
        
        return b;
    }
}