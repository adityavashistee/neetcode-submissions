class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s: strs) {
            sb.append(s.length()).append('#').append(s);
        }
        // System.out.println(sb.toString());
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> output = new ArrayList<>();
        for (int i =0; i<str.length(); i++) {
            // System.out.println(i);
            StringBuilder sb = new StringBuilder();
            while(str.charAt(i) != '#') {
                sb.append(str.charAt(i));
                i++;
            }
            i++;
            int len = Integer.valueOf(sb.toString());
            // System.out.println(str.substring(i, i+len));
            output.add(str.substring(i, i+len));
            i = i+len-1;
        }
        return output;
    }
}
