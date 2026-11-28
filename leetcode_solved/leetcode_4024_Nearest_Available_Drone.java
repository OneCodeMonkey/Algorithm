// Runtime 1 ms Beats 100.00% 
// Memory 46.46 MB Beats 59.33%
// .
// T:O(n), S:O(1)
// 
class Solution {
    public int nearestDrone(int[][] drones, int[] target) {
        HashMap<Integer, List<Integer>> disToIndexes = new HashMap<>();
        int minDis = Integer.MAX_VALUE, ret = -1;
        for (int i = 0; i < drones.length; i++) {
            int[] drone = drones[i];
            int dis = Math.abs(drone[0] - target[0]) + Math.abs(drone[1] - target[1]);
            if (dis > drone[2]) {
                continue;
            }
            if (dis < minDis) {
                minDis = dis;
                ret = i;
            }
        }

        return ret;
    }
}
