class Solution {
    int[] answer;
    public int[] solution(int[][] arr) {
        answer = new int[2];
        
        int length = arr.length;
        
        for(int i=0;i<length;i++){
            for(int j=0;j<length;j++){
                if(arr[i][j] == 0){
                    answer[0] += 1;
                }else{
                    answer[1] += 1;
                }
            }
        }
        
        sliceCount(0, 0, arr, length);
        
        return answer;
    }
    
    void sliceCount(int x, int y, int[][] arr, int length){
        if(length == 1){
            return;
        }
        
        int value = arr[x][y];
        boolean b = true;
        
        outer:
        for(int i=x;i<x+length;i++){
            for(int j=y;j<y+length;j++){
                if(arr[i][j] != value){
                    b = false;
                    break outer;
                }
            }
        }
        
        if(!b){ //같은 수가 아닌 경우
            length = length/2;
            sliceCount(x,y,arr,length);
            sliceCount(x+length,y,arr,length);
            sliceCount(x,y+length,arr,length);
            sliceCount(x+length,y+length,arr,length);
        }else{ // 같은 수인 경우
            if(value == 0){
                answer[0] = answer[0] - (length*length - 1);
            }else{
                answer[1] = answer[1] - (length*length - 1);
            }
        }
    }
}