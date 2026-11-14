class Solution {
    public int[] solution(int[] prices) {
        int[] answer = new int[prices.length];
        
        for(int i=0;i<prices.length;i++){
            int cur = prices[i];
            int time = 0;
            for(int j=i+1;j<prices.length;j++){
                int next = prices[j];
                time++;
                if(cur > next){
                    break;
                }
            }
            answer[i] = time;
        }
        
        return answer;
    }
}