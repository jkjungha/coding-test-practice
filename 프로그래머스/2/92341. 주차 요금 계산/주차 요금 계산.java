import java.util.*;

class Solution {
    public int[] solution(int[] fees, String[] records) {
        int Btime = fees[0];
        int Bprice = fees[1];
        int Ftime = fees[2];
        int Fprice = fees[3];
        
        List<Integer> answer = new ArrayList<>();
        Map<String, Integer> input = new HashMap<>();
        Map<String, Integer> cal = new TreeMap<>();
        
        final int defaultTime = 23*60 + 59;
        
        for(String record : records){
            String[] cur = record.split(" ");
            String carTime = cur[0];
            String carNum = cur[1];
            String carInOut = cur[2];
            
            String[] t = carTime.split(":");
            int time = Integer.parseInt(t[0])*60 + Integer.parseInt(t[1]);
            
            if(carInOut.equals("IN")){
                input.put(carNum, time);
            }else{
                cal.put(carNum, cal.getOrDefault(carNum,0) + time - input.get(carNum));
                input.remove(carNum);
            }
        }
        
        for(String key : input.keySet()){
            cal.put(key, cal.getOrDefault(key,0) + defaultTime - input.get(key));
        }
    
        
        for(String key : cal.keySet()){
            int curTime = cal.get(key);
            
            if(curTime <= Btime){
                answer.add(Bprice);
            }else{
                int dis = curTime - Btime;
                int extra = (dis + Ftime - 1 )/Ftime;
                answer.add(Bprice + extra*Fprice);
            }
        }
        
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}