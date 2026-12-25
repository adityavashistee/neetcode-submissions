class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()) {
            return false;
        }
        int len = s.length();
        int[] hash = new int[256];
        for(int i = 0; i<len; i++) {
            int charIndexS = s.charAt(i);
            int charIndexT = t.charAt(i);
            // System.out.println(charIndexS);
            // System.out.println(charIndexT);
            hash[charIndexS]++;
            hash[charIndexT]--;
        }

        for (int j =0; j<256; j++) {
            if(hash[j] != 0) {
                return false;
            }
        }
        return true;
    }
}
