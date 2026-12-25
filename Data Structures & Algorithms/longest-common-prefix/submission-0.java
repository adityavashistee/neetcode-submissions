class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length < 1) {
            return "";
        } 

        int start = 0;
        int end = strs[0].length();
        char[] indexString = strs[0].toCharArray();
        for(int i = 1; i<strs.length; i++) {
            char[] testString = strs[i].toCharArray();
            end = Math.min(end, testString.length);
            
            for(int j =0; j<end; j++) {
                if(indexString[j] == testString[j]) {
                    continue;
                }
                end = j;
            }
            if(end == 0) {
                return "";
            }
        }

        return strs[0].substring(0,end);
    }
}