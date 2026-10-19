import java.util.*;

class Solution {
    int solution(int[][] land) {
        int answer = 0;
        int n = land.length;

        //같은 열을 연속해서 밟을 수 없음
        for(int i=1;i<n;i++){
            for(int j=0;j<4;j++){
                int max = 0;
                for(int k=0;k<4;k++){
                    if(j != k && max < land[i-1][k]) max = land[i-1][k]; 
                }
                land[i][j] += max;
            }
        }
        
        for(int i=0;i<4;i++){
            if(answer < land[n-1][i]){
                answer = land[n-1][i];
            }
        }

        return answer;
    }
}