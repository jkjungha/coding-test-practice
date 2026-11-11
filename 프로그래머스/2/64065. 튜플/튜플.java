import java.util.*;

class Solution {
    public int[] solution(String s) {
        List<String> answer = new ArrayList<>();
        
        String s1 = s.substring(2, s.length()-2);
    
        String[] strList = s1.split("\\},\\{");
        
        Set<String> set = new HashSet<>();
        
        Arrays.sort(strList, (a,b) -> a.length() - b.length());
        
        for(String str : strList){
            String[] str1List = str.split(",");
            
            for(String str1 : str1List){
                if(set.add(str1)) answer.add(str1);
            }
        }
        
        return answer.stream().mapToInt(Integer::parseInt).toArray();
    }
}