class Solution {
    public int jump(int[] nums) {
        int totalJumps = 0;
        int coverage = 0;
        int destination = nums.length - 1;
        int lastJmpIdx = 0;
        if(nums.length == 1)
        return 0;
        for(int i = 0; i < nums.length; i++){
            coverage = Math.max(coverage, i + nums[i]);

            if(i == lastJmpIdx){
                lastJmpIdx = coverage;
                totalJumps++;
                if(lastJmpIdx >= destination){
                    return totalJumps;
                }
            }
        }
        return totalJumps;
    }
}