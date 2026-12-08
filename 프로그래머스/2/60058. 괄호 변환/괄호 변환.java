import java.util.*;

class Solution {
    public String solution(String p) {
        String answer = "";
        
        answer = convertStr(p);
        
        return answer;
    }
    
    String convertStr(String w){
        String r = "";
        
        if(w.isEmpty()){
            return "";
        }
        
        String[] getUV = getStr(w);
        
        String u = getUV[0];
        String v = getUV[1];
        
        if(ifRightStr(u)){
            r += u;
            r += convertStr(v);
        }else{
            String a = "(";
            a += convertStr(v);
            a += ")";
            a += reverseStr(u.substring(1,u.length()-1));
            r = a;
        }
        
        return r;
    }
    
    String reverseStr(String str){
        String r = "";
        
        for(int i=0;i<str.length();i++){
            if(str.charAt(i) == '('){
                r += ")";
            }else{
                r += "(";
            }
        }
        return r;
    }
    
    String[] getStr(String w){
        int index = 0;
        int left = 0;
        int right = 0;
        String u = "";
        String v = "";
        for(index = 0;index<w.length();index++){
            if(w.charAt(index) == '('){
                left++;
            }else{
                right++;
            }
            if(left == right){
                break;
            }
        }
        
        u = w.substring(0,index+1);
        v = w.substring(index+1);
        
        return new String[]{u,v};
    }
    
    boolean ifRightStr(String str){
        String[] strList = str.split("");
        int cnt = 0;
        
        for(String s : strList){
            if(s.equals("(")){
                cnt++;
            }else{
                cnt--;
            }
            if(cnt < 0){
                return false;
            }
        }
        
        return true;
    }
    
}