class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String str : strs){
            char[] tempArray = str.toCharArray();
            Arrays.sort(tempArray);
            String tempString = String.valueOf(tempArray);
            if(!map.containsKey(tempString)){
                map.put(tempString, new ArrayList<>());
            }
            map.get(tempString).add(str);
        }
        return new ArrayList<>(map.values());
    }
}