import java.util.*;

class Solution {
    public int[] solution(int n) {
        int N = n*(n+1)/2;
        int[][] temp = new int[n][n];
        int[] answer = new int[N];
        int i = 1;
        int x = 0;
        int y = 0;
        int direction = 0;
        
        while(i <= N){
            temp[x][y] = i;
            if(i == N){
                break;
            }
            
            if(direction == 0){
                if(x+1 >= n || temp[x+1][y] != 0){
                    direction = 1;
                    y++;
                }else{
                    x++;
                }
            }else if(direction == 1){
                if(y+1 > x || temp[x][y+1] != 0){
                    direction = 2;
                    x--;y--;
                }else{
                    y++;
                }
            }else{
                if(x-1 < 0 || y-1 < 0 || temp[x-1][y-1] != 0){
                    direction = 0;
                    x++;
                }else{
                    x--;y--;
                }
            }
            i++;
        }
        int a = 0;
        for(int k=0;k<n;k++){
            for(int j=0;j<=k;j++){
                answer[a++] = temp[k][j];
            }
        }        
        return answer;
    }
}