class Solution {
    public String solution(String new_id) {
        String answer = "";

        //1단계
        new_id = new_id.toLowerCase();
        //2단계
        new_id = new_id.replaceAll("[^a-z0-9._-]", "");
        //3단계
        new_id = new_id.replaceAll("\\.{2,}", ".");
        //4단계
        if(new_id.startsWith(".")){
            new_id = new_id.substring(1);
        }
        if(new_id.endsWith(".")){
            new_id = new_id.substring(0, new_id.length()-1);
        }
        //5단계
        if(new_id.isEmpty()){
            new_id = "a";
        }
        //6단계
        if(new_id.length() >= 16){
            new_id = new_id.substring(0,15);
            if(new_id.endsWith(".")){
                new_id = new_id.substring(0,14);
            }
        }
        //7단계 
        if(new_id.length() <= 2){
            String last = new_id.charAt(new_id.length()-1) + "";
            new_id += last.repeat(3 - new_id.length());
        }
        
        answer = new_id;
        
        return answer;
    }
}