class Solution {
    int[] answer = new int[2];
    public int[] solution(int[][] arr) {
        sliceCount(0,0,arr,arr.length);
        return answer;
    }
    void sliceCount(int x, int y, int[][] arr, int length){
        int value = arr[x][y];
        
        for(int i=x;i<x+length;i++){
            for(int j=y;j<y+length;j++){
                if(arr[i][j] != value){
                    int half = length/2;
                    sliceCount(x,y,arr,half);
                    sliceCount(x+half,y,arr,half);
                    sliceCount(x,y+half,arr,half);
                    sliceCount(x+half,y+half,arr,half);
                    return;
                }
            }
        }
        answer[value]++;
    }
}