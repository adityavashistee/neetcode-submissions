class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for(String s : strs) {
            char[] ch = s.toCharArray();
            Arrays.sort(ch);
            String sortedStr = new String(ch);
            if (map.containsKey(sortedStr)) {
                map.get(sortedStr).add(s);
            } else {
                List<String> stringList = new ArrayList<>();
                stringList.add(s);
                map.put(sortedStr, stringList);
            }
        }
        List<List<String>> output = new ArrayList<>();
        for(String s: map.keySet()) {
            output.add(map.get(s));
        }
        return output;
    }
}
