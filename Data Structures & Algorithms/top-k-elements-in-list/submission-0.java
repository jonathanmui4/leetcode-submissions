class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] result = new int[k];

        HashMap<Integer, Integer> count = new HashMap<>();
        PriorityQueue<Map.Entry<Integer, Integer>> maxHeap = new PriorityQueue<>((a , b) -> Integer.compare(b.getValue(), a.getValue()));

        for (int num : nums) {
            count.put(num, count.getOrDefault(num,0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            maxHeap.add(entry);
        }

        for (int i = 0; i < k; i++) {
            result[i] = maxHeap.poll().getKey();
        }

        return result;
        
    }
}
