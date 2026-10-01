class Solution {
    public int solution(int[] numbers, int target) {
        return dfs(numbers, target, 0, 0);
    }
    
    int dfs(int[] numbers, int target, int index, int sum){
        if(index == numbers.length){
            if(sum == target){
                return 1;
            }else{
                return 0;
            }
        }
        int a = numbers[index];
        index++;
        
        return dfs(numbers, target, index, sum+a) + dfs(numbers, target, index, sum-a);
    }
}