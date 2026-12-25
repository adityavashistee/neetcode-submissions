class Solution {
    public boolean validPalindrome(String s) {
        int i =0;
        int j = s.length() - 1;
        int temp = 0;
        while(i < j) {
            if(s.charAt(i) != s.charAt(j)) {
                return isValidPalindrome(s, i, j-1) || isValidPalindrome(s, i+1, j) ;
            }
            i++;
            j--;
        }
        return true;
    }

    private boolean isValidPalindrome( String s, int i, int j) {
        while(i<j) {
            if(s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}