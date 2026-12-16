class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), candidates, 0, target);
        return result;
    }
    private void backtrack(List<List<Integer>> result, ArrayList<Integer> temp, int[] nums, int start, int target){
        if(target == 0){
            result.add(new ArrayList<>(temp));
        }
        else if(target < 0){
            return;
        }
        for(int i = start; i < nums.length; i++){
            temp.add(nums[i]);
            backtrack(result, temp, nums, i, target - nums[i]);
            temp.remove(temp.size() - 1);
        }
    }
}