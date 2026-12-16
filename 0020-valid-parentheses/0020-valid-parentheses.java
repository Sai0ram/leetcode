class Solution {
    public boolean isValid(String s) {
        Stack<Character> ans = new Stack<>();
        for(char a : s.toCharArray()){
            if(a == '('){
                ans.push(')');
            }
            else if(a == '['){
                ans.push(']');
            }
            else if(a == '{'){
                ans.push('}');
            }
            else if(ans.isEmpty() || ans.pop() != a){
                return false;
            }
        }
        return ans.isEmpty();
    }
}