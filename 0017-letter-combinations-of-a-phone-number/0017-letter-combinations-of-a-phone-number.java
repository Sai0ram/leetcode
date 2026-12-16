class Solution {
    private String[] keyPadBtns = {"", "", "abc", "def","ghi","jkl", "mno","pqrs", "tuv", "wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if(digits == null || digits.length() == 0){
            return result;
        }
        backtrack(result, digits, "", 0);
        return result;
    }
    private void backtrack(List<String> result, String digits, String temp, int start){
        if(temp.length() == digits.length()){
            result.add(temp);
            return;
        }
        String letters = keyPadBtns[digits.charAt(start) - '0'];
        for(char letter : letters.toCharArray()){
            backtrack(result, digits, temp + letter, start + 1);
        }
    }
}