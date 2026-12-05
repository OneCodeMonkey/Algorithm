// Runtime 6 ms Beats 1.36% 
// Memory 46.53 MB Beats 5.71%
// .
// T:O(n), S:O(n)
// 
class Solution {
    public int countSpecialIntegers(int[] nums) {
        HashMap<Integer, Integer> count = new HashMap<>(), numberIndexMin = new HashMap<>(), numberIndexMax = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            count.merge(nums[i], 1, Integer::sum);
            if (numberIndexMin.containsKey(nums[i])) {
                numberIndexMax.put(nums[i], i);
            } else {
                numberIndexMin.put(nums[i], i);
            }
        }

        int ret = 0;
        for (int i : count.keySet()) {
            if (count.get(i) == 1) {
                ret++;
            } else {
                if ((numberIndexMax.get(i) - numberIndexMin.get(i) + 1) == count.get(i)) {
                    ret++;
                }
            }
        }

        return ret;
    }
}
