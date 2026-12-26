import java.util.*;
import java.util.stream.*;

class Solution {
    public long solution(String expression) {
        String[][] orders = {
            {"*", "-", "+"}, {"*", "+", "-"},
            {"-", "*", "+"}, {"-", "+", "*"},
            {"+", "-", "*"}, {"+", "*", "-"}
        };
        
        String[] numStr = expression.split("[-+*]");
        String[] opStr = expression.split("[0-9]+");
        
        List<Long> numList = Arrays.stream(numStr).map(Long::parseLong).collect(Collectors.toCollection(ArrayList::new));
        List<String> opList = new ArrayList<>(Arrays.asList(opStr));
        opList.remove(0);
        long max = 0;
        
        for(String[] order : orders){
            List<Long> nums = new ArrayList<>(numList);
            List<String> ops = new ArrayList<>(opList);
            
            for(String o : order){
                int j = 0;
                while(j < ops.size()){
                    if(ops.get(j).equals(o)){
                        cal(o, j, nums, ops);
                    }else{
                        j++;
                    }
                }
            }
            
            max = Math.max(max, Math.abs(nums.get(0)));
        }
        
        return max;
    }
    
    void cal(String o, int j, List<Long> nums, List<String> ops){
        long a = nums.get(j);
        long b = nums.get(j+1);
        long answer = 0;
        
        if(o.equals("*")){
            answer = a*b;
        }else if(o.equals("-")){
            answer = a-b;
        }else{
            answer = a+b;
        }
        
        nums.set(j, answer); nums.remove(j+1);
        ops.remove(j);
    }
    
}