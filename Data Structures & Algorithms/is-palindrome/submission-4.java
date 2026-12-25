class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        char[] ch = s.toCharArray();
        int i =0;
        int j = ch.length-1;
        while(i<j) {
            if(!isAlphaNumeric(ch[i])) {
                i++;
                continue;
            }
            if(!isAlphaNumeric(ch[j])) {
                j--;
                continue;
            }
            if (ch[i] != ch[j]) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    private boolean isAlphaNumeric(char c) {
        if(c >= 'a' && c <='z') 
            return true;
        // if(c >= 'A' && c <='Z') 
        //     return true;

        if(c >= '0' && c <='9') 
            return true;
        
        return false;
    }
}
