class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        if(nums.length < 3){
            return new ArrayList<>();
        }
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            if(i > 0 && nums[i] == nums[i - 1]){
                continue;
            }
            int left = i + 1;
            int right = nums.length - 1;
            while(left < right){
                int total = nums[i] + nums[left] + nums[right];
                if(total > 0){
                    right--;
                }
                else if(total < 0){
                    left++;
                }
                else{
                    ans.add(Arrays.asList(nums[right], nums[i], nums[left]));
                    left++;
                    while(nums[left] == nums[left - 1] && left < right){
                        left++;
                    }
                }
            }
        }
        return ans;

    }
}