class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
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
            if(i > start && nums[i] == nums[i - 1]){
                continue;
            }
            temp.add(nums[i]);
            backtrack(result, temp, nums, i + 1, target - nums[i]);
            temp.remove(temp.size() - 1);
        }
    }
}