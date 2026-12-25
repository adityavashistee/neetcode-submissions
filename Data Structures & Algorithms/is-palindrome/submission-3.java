class Solution {
    public boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length()-1;
        // System.out.println(isValid('0'));
        while(i<j) {
            if(!isValid(s.charAt(i))){
                i++;
                continue;
            }
            if(!isValid(s.charAt(j))){
                j--;
                continue;
            }
            // System.out.println(i);
            // System.out.println(j);
            // System.out.println(isSame(s.charAt(i), s.charAt(j)));
            if(Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j)) ) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    private boolean isValid(char c) {
        if( (c>='a' && c <= 'z') || (c>='A' && c <= 'Z') || (c>='0' && c <= '9')) {
            return true;
        }
        return false;
    }

    private boolean isSame(char a, char b) {
        if ( a == b ) return true;
        if(a>='0' && a<= '9' || b>='0' && b<= '9') {
            return a==b;
        }
        if ( a>= 'a' && a<= 'z') {
            return a - 'a' == b-'A';
        }
        return a - 'A' == b-'a';
    }
}
