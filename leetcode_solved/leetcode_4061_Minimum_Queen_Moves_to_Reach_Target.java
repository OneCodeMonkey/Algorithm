// Runtime 1 ms Beats 95.71% 
// Memory 44.24 MB Beats 24.70%
// .
// T:O(1), S:O(1)
// 
class Solution {
    public int minQueenMoves(int[] source, int[] target) {
        int ret = 0, x1 = source[0], y1 = source[1], x2 = target[0], y2 = target[1];
        if (x1 != x2 || y1 != y2) {
            if (x1 == x2 || y1 == y2) {
                ret = 1;
            } else if (Math.abs(x1 - x2) == Math.abs(y1 - y2)) {
                ret = 1;
            } else {
                ret = 2;
            }
        }

        return ret;
    }
}
