// Runtime 1 ms Beats 99.99% 
// Memory 43.26 MB Beats 99.14%
// .
// T:O(n), S:O(1)
// 
class Solution {
    public int minRotations(String s) {
        int cur = 0, ret = 0;
        for (char c : s.toCharArray()) {
            int cur1 = (int) (c - '0');
            int step = Math.min(Math.abs(cur1 - cur), Math.abs(cur1 + 10 - cur));
            step = Math.min(step, Math.abs(cur + 10 - cur1));
            // System.out.println(cur + "->" + cur1 + " - " + step);

            ret += step;
            cur = cur1;
        }

        return ret;
    }
}
