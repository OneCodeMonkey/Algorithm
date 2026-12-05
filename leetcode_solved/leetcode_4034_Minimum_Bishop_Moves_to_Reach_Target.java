// Runtime 1 ms Beats 100.00% 
// Memory 43.84 MB Beats 100.00%
// 先判断是否在一个对角线组中，如果不在，不可能走到。如果在，判断是一步还是两步
// T:O(1), S:O(1)
// 
class Solution {
    public int minBishopMoves(int[] source, int[] target) {
        int x0 = source[0], y0 = source[1], x1 = target[0], y1 = target[1];
        if (Math.abs(x0 + y0 - x1 - y1) % 2 == 1) {
            return -1;
        }

        return ((x0 + y0 - (x1 + y1)) == 0 || (x0 - y0 == x1 - y1)) ? 1 : 2;
    }
}
