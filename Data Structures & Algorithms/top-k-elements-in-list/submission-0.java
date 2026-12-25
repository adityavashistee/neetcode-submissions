class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i : nums) {
            map.put(i, map.getOrDefault(i, 0) +1);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> pq = 
        new PriorityQueue<>(
            (a,b) -> Integer.compare(b.getValue(), a.getValue())
            );
        pq.addAll(map.entrySet());
        // System.out.println(pq.poll());
        // System.out.println(pq);
        int[] output = new int[k];
        int i = 0;
        while(!pq.isEmpty() && i<k) {
            output[i++] = pq.poll().getKey();
        }

        return output;
    }
}
