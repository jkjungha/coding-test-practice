import java.util.*;

class Solution {
    public String[] solution(String[] record) {
        //출력
        List<String[]> list = new ArrayList<>();
        
        //아이디에 해당되는 닉네임
        Map<String, String> map = new HashMap<>();
        
        List<String> answer = new ArrayList<>();
        
        for(String rec : record){
            String[] str = rec.split(" ");
            
            if(!str[0].equals("Leave")) map.put(str[1], str[2]);
            if(!str[0].equals("Change")) list.add(str);
            
        }
        
        for(int i=0;i<list.size();i++){
            String[] str = list.get(i);
            if(str[0].equals("Enter")) answer.add(map.get(str[1])+"님이 들어왔습니다.");
            if(str[0].equals("Leave")) answer.add(map.get(str[1])+"님이 나갔습니다.");
        }
        
        return answer.toArray(new String[0]);
    }
}