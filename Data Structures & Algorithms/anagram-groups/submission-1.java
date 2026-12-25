class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map, ArrayList<String>> output = new HashMap<>();
        for (String s: strs) {
            char[] ch = s.toCharArray();
            Map<Character, Integer> map = new HashMap<>();
            for(char c : ch) {
                // if(map.containsKey(c)) {
                //     mapmap.get(c)
                // }
                map.put(c, map.getOrDefault(c,0) + 1);
            }

            ArrayList<String> list = output.getOrDefault(map, new ArrayList<String>());
            list.add(s);
            output.put(map, list);
            // output.put(map, output.getOrDefault(map, new ArrayList<String>()).add(s));
            // System.out.println(map);
            // System.out.println(output);
        }
        List<List<String>> response = new ArrayList<List<String>>();
        for(ArrayList<String> lists : output.values()) {
            response.add(lists);
        }
        // System.out.println(response);
        return response;
    }
}
