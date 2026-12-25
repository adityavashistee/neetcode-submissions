class Solution {
    public String mergeAlternately(String word1, String word2) {
        char[] ch = new char[word1.length() + word2.length()];
        int i=0;
        while(i< word1.length() && i< word2.length()) {
            ch[2*i] = word1.charAt(i);
            ch[2*i+1] = word2.charAt(i);
            i++;
        }
        int k=2*i;
        while (i<word1.length()) {
            ch[k] = word1.charAt(i);
            i++;
            k++;
        } 

        while (i<word2.length()) {
            ch[k] = word2.charAt(i);
            i++;
            k++;
        } 
        return new String(ch);
    }
}