import java.util.*;

class Solution {
    public int solution(int n, int[][] costs) {
        int answer = 0;
        
        int[] groups = new int[n];
        
        for(int i=0;i<n;i++){
            groups[i] = i;
        }
        
        Arrays.sort(costs, (a,b) -> a[2] - b[2]);
        
        for(int i=0;i<costs.length;i++){
            int node1 = costs[i][0];
            int node2 = costs[i][1];
            int d = costs[i][2];
            
            if(groups[node1] == groups[node2]){
                continue;
            }
            
            int g1 = groups[node1];
            int g2 = groups[node2];
            groups[node2] = g1;
            
            for(int j=0;j<n;j++){
                if(groups[j] == g2){
                    groups[j] = g1;
                }
            }
            
            answer += d;
            
            int a = groups[0];
            int total = 0;
            
            for(int j=0;j<n;j++){
                if(groups[j] == a){
                    total++;
                }
            }
            
            if(total == n){
                break;
            }
        }
        
        return answer;
    }
}