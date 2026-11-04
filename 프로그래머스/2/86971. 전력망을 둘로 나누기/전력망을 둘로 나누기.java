import java.util.*;

class Solution {
    Map<Integer, List<Integer>> map;
    int[] visited;
    
    public int solution(int n, int[][] wires) {
        map = new HashMap<>();
        
        for(int i=1;i<=n;i++){
            map.put(i, new ArrayList<>());
        }
        
        for(int[] wire : wires){
            map.get(wire[0]).add(wire[1]);
            map.get(wire[1]).add(wire[0]);
        }
        
        visited = new int[n+1];
        int min = Integer.MAX_VALUE;
        
        for(int[] wire : wires){
            int a = wire[0];
            int b = wire[1];
            int countA = 0;
            int countB = 0;
            
            List<Integer> list1 = map.get(a);
            visited[a] = 1;
            countA++;
            for(int l : list1){
                if(l == b) continue;
                countA += countNum(l);
            }
            visited[a] = 0;
            
            countB = n - countA;
            
            int gap = Math.abs(countA - countB);
            
            if(min > gap){
                min = gap;
            }
        }
        
        return min;
    }
    
    int countNum(int start){
        int count = 0;
        
        List<Integer> list = map.get(start);
        visited[start] = 1;
        count++;
        for(int l : list){
            if(visited[l] == 1) continue;
            count += countNum(l);
        }
        visited[start] = 0;
        return count;
    }
}