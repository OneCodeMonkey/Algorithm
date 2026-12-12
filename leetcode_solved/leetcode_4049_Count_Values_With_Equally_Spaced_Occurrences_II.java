// Runtime 206 ms Beats 5.11% 
// Memory 259.71 MB Beats 43.97%
// Map.
// T:O(n), S:O(n)
// 
class Solution {
    public int countSpecialIntegers(int[] nums) {
        HashMap<Integer, Integer> count = new HashMap<>(), lastIndex = new HashMap<>(), initialDiffSum = new HashMap<>();
        HashMap<Integer, Boolean> isInvalid = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int val = nums[i];
            count.merge(val, 1, Integer::sum);
//            if (count.get(val) > 3) {
//                isInvalid.put(val, false);
//                continue;
//            }
            if (lastIndex.containsKey(val)) {
                if (initialDiffSum.containsKey(val)) {
                    if (i - lastIndex.get(val) != initialDiffSum.get(val)) {
                        isInvalid.put(val, false);
                    }
                }
                initialDiffSum.putIfAbsent(val, i - lastIndex.get(val));
            }
            lastIndex.put(val, i);
        }
        int ret = 0;
        for (int i : count.keySet()) {
            if (count.get(i) >= 3 && isInvalid.getOrDefault(i, true)) {
                ret++;
            }
        }

        return ret;
    }
}
