// Runtime 6 ms Beats 28.89% 
// Memory 46.99 MB Beats 58.87%
// brute-force
// T:O(n^2), S:O(1)
// 
class Solution {
    public int countIntersectingIntervals(int[][] intervals) {
        int ret = 0, row = intervals.length;
        for (int i = 0; i < row; i++) {
            for (int j = i + 1; j < row; j++) {
                if (intervals[i][1] == intervals[j][0] || intervals[i][1] == intervals[j][1] || intervals[i][0] == intervals[j][0] || intervals[i][0] == intervals[j][1]) {
                    ret++;
                } else if (intervals[i][1] > intervals[j][0] && intervals[i][0] < intervals[j][1]) {
                    ret++;
                } else if (intervals[i][0] < intervals[j][1] && intervals[i][1] > intervals[j][0]) {
                    ret++;
                }
            }
        }

        return ret;
    }
}
