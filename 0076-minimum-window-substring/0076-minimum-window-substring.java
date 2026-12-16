class Solution {
    public String minWindow(String s, String t) {
        int slen = s.length();
        int tlen = t.length();
        if(tlen > slen){
            return "";
        }
        int[] freqArr = new int[256];
        for(char ch : t.toCharArray()){
            freqArr[ch]++;
        }
        int left = 0;
        int minLen = Integer.MAX_VALUE;
        int startPoint = 0;
        int required = t.length();
        for(int right = 0; right < slen; right++){
            if(freqArr[s.charAt(right)]-- > 0){
                required--;
            }

            while(required == 0){
                if((right - left + 1) < minLen){
                    minLen = right - left + 1;
                    startPoint = left;
                }
                if(freqArr[s.charAt(left++)]++ == 0){
                    required++;
                }
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(startPoint, startPoint + minLen);
    }
}