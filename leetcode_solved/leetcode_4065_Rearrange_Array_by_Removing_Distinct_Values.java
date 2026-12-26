// Runtime 12 ms Beats 11.07% 
// Memory 47.48 MB Beats 24.82%
// Ordered Map
// T:O(n), S:O(n)
// 
class Solution {
    public int[] rearrangeArray(int[] nums) {
        TreeMap<Integer, Integer> record = new TreeMap<>();
        for (int i : nums) {
            record.merge(i, 1, Integer::sum);
        }
        int[] ret = new int[nums.length];
        int pos = 0;
        HashMap<Integer, Integer> addCount = new HashMap<>();
        while (true) {
            boolean singleRound = false;
            for (int key : record.keySet()) {
                if (addCount.containsKey(key) && addCount.get(key).intValue() == record.get(key)) {
                    continue;
                }
                ret[pos++] = key;
                addCount.merge(key, 1, Integer::sum);
                singleRound = true;
            }
            if (!singleRound) {
                break;
            }
        }

        return ret;
    }
}
