class Solution {
    public int[][] merge(int[][] intervals) {
        if(intervals.length <= 1) return intervals;
        Arrays.sort(intervals, Comparator.comparingInt(i -> i[0]));
        List<int[]> result = new ArrayList<>();
        int[] oldInterval = intervals[0];
        result.add(oldInterval);
        for(int[] newInterval: intervals){
            if(newInterval[0] <= oldInterval[1]){
                oldInterval[1] = Math.max(newInterval[1], oldInterval[1]);
            }
            else{
                oldInterval = newInterval;
                result.add(newInterval);
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}