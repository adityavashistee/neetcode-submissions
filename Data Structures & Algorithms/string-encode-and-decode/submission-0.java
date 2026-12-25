class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s : strs) {
            sb.append(s.length());
            sb.append("#");
            sb.append(s);
        }
        // System.out.println(sb.toString());
        return sb.toString();
    }

    public List<String> decode(String str) {
        int i = 0;
        int len = 0;
        List<String> output = new ArrayList<>();
        while( i< str.length()) {
            while(str.charAt(i)!='#') {
                len = (10 * len) + (str.charAt(i)-'0');
                // System.out.println(len);
                i++;
            }
            i = i +1;
            output.add(str.substring(i, i+len));
            i = i+ len;
            len = 0;
        }
        return output;
    }
}
